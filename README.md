# Festival Tap Ports (`com.festivaltap:ports`)

Standalone, dependency-free JPMS contract module (`com.festivaltap.core.ports`) defining the hexagonal boundary of the **Festival Tap** platform.

This module isolates driving adapters (REST API, CLI, event consumers) and driven adapters (persistence, pricing, messaging) from internal domain models and business logic (`festival-tap/core`). Adapter developers can compile, test, and integrate against this artifact knowing **only** the `ports` contract.

---

## Architecture & Module Rules

- **Runtime & Module System:** Java 24+ (`maven.compiler.release=24`), packaged as a JPMS module (`com.festivaltap.core.ports`) with `Automatic-Module-Name` set for build-tool compatibility.
- **Zero Production Dependencies:** Compiles strictly against `java.base`. Frameworks (Spring Boot, Micronaut, Quarkus), web/HTTP libraries, serialization frameworks (Jackson), and cloud SDKs are explicitly banned via `maven-enforcer-plugin`.
- **Test Scope Only:** JUnit 5 and AssertJ are permitted exclusively in `<scope>test</scope>`.
- **No Split Packages:** All boundary contracts live under `com.festival.tap.core.ports.*`. Domain models, use-case implementations, and internal domain exceptions in `festival-tap/core` must reside in separate packages (e.g., `com.festival.tap.core.domain.*`).

---

## Package Structure

```text
com.festival.tap.core.ports
├── dto
│   ├── PourSessionDto          # Immutable record representing a dispensing session
│   ├── TapDto                  # Immutable record representing tap state/metadata
│   ├── TapEventDto             # Immutable record representing a recorded tap event
│   └── TapUsageReportDto       # Immutable record summarizing usage & billing metrics
├── exception
│   ├── FestivalException       # Base boundary exception carrying category & errorCode
│   ├── PortErrorCategory       # Transport-neutral classification (INVALID_INPUT, NOT_FOUND, CONFLICT, INTERNAL_ERROR)
│   ├── InvalidTapCommandException  # Structural command validation error (HTTP 400)
│   ├── TapNotFoundException    # Target tap resource missing (HTTP 404)
│   └── TapConflictException    # State transition or sequence conflict (HTTP 409)
├── in
│   ├── command                 # Passive command records enforcing structural presence/format
│   ├── TapCreationUseCase      # Inbound port for registering/creating taps
│   ├── TapEventIngressUseCase  # Inbound port for recording tap lifecycle/pour events
│   ├── TapListUseCase          # Inbound port for querying available taps
│   └── TapUsageReportFetchingUseCase # Inbound port for retrieving usage reports
└── out
    ├── PricingPort             # Outbound SPI for beverage pricing lookup
    ├── TapEventFetchingPort    # Outbound SPI for reading append-only tap events
    ├── TapEventPublishingPort  # Outbound SPI for appending/publishing tap events
    ├── TapRegistryPort         # Outbound SPI for tap persistence & lookup
    └── TimeProviderPort        # Outbound SPI for deterministic clock access
```

---

## Boundary Exception Contract (For Adapter Developers)

Adapters must **never** import or downcast to internal `core` domain exceptions (such as `TapAlreadyOpenException` or `SequenceConflictException`). Instead, map responses directly using `FestivalException`, `PortErrorCategory`, and `errorCode()`:

| Boundary Exception | `PortErrorCategory` | Default / Example `errorCode()` | Typical REST Mapping |
| :--- | :--- | :--- | :--- |
| `InvalidTapCommandException` | `INVALID_INPUT` | `INVALID_TAP_COMMAND` | `400 Bad Request` |
| `TapNotFoundException` | `NOT_FOUND` | `TAP_NOT_FOUND` | `404 Not Found` |
| `TapConflictException` | `CONFLICT` | `TAP_CONFLICT`, `TAP_ALREADY_OPEN`, `TAP_ALREADY_CLOSED`, `SEQUENCE_CONFLICT` | `409 Conflict` |
| `FestivalException` (base) | `INTERNAL_ERROR` | `CORRUPTED_EVENT_STREAM` or `null` | `500 Internal Server Error` |

### Example REST Error Handling

```java
public ResponseEntity<ApiError> handleFestivalException(FestivalException ex, String path) {
    HttpStatus status = switch (ex.category()) {
        case INVALID_INPUT  -> HttpStatus.BAD_REQUEST;
        case NOT_FOUND      -> HttpStatus.NOT_FOUND;
        case CONFLICT       -> HttpStatus.CONFLICT;
        case INTERNAL_ERROR -> HttpStatus.INTERNAL_SERVER_ERROR;
    };
    return ResponseEntity.status(status)
            .body(ApiError.of(status, ex.errorCode(), ex.getMessage(), path));
}
```

---

## Building & Local Installation

Requires **JDK 24+** and **Maven 3.9+**.

```bash
# Compile, enforce architectural boundaries, and run tests
mvn clean verify

# Install ports-<version>.jar to local Maven repository (~/.m2/repository)
mvn clean install
```

---

## Consuming via GitHub Packages

Add the `festival-tap` GitHub Packages repository and dependency to your consumer `pom.xml`:

```xml
<repositories>
    <repository>
        <id>github-festival-tap</id>
        <url>[https://maven.pkg.github.com/festival-tap/ports](https://maven.pkg.github.com/festival-tap/ports)</url>
    </repository>
</repositories>

<dependencies>
    <dependency>
        <groupId>com.festivaltap</groupId>
        <artifactId>ports</artifactId>
        <version>1.0.0</version>
    </dependency>
</dependencies>
```

For JPMS consumers, require the module in `module-info.java`:

```java
module your.adapter.module {
    requires com.festivaltap.core.ports;
}
```

---

## CI/CD & Publishing

- **Pull Requests to `main`:** Runs `mvn -B clean verify` to validate compilation, JPMS module rules, enforcer policies, and unit tests.
- **Pushes to `main`:** Verifies and automatically publishes `ports-<version>.jar` to GitHub Packages (`https://maven.pkg.github.com/festival-tap/ports`) via `.github/workflows`.