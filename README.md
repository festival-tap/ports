# Festival Tap Ports (`com.festivaltap:ports`)

Standalone, dependency-free JPMS contract module (`com.festivaltap.core.ports`) defining the inner hexagonal boundary of the **Festival Tap** platform.

This module isolates driving adapters (REST API, CLI, event consumers) and driven adapters (persistence, pricing, messaging) from internal domain models and business logic (`festival-tap/core`). Adapter developers never touch `core` internals—instead, they build against **`ports`** (for the Java application boundary) paired with **`festival-tap/api-contract`** (for the external OpenAPI/Swagger wire protocol).

## Table of Contents

- [Two Complementary Contracts (The Adapter Sandwich)](#two-complementary-contracts-the-adapter-sandwich)
- [Architecture & Module Rules](#architecture--module-rules)
- [Package Structure](#package-structure)
- [Boundary Exception Contract (For Adapter Developers)](#boundary-exception-contract-for-adapter-developers)
- [Building & Local Installation](#building--local-installation)
- [Consuming via GitHub Packages](#consuming-via-github-packages)
- [CI/CD & Publishing](#cicd--publishing)

---

## Two Complementary Contracts (The Adapter Sandwich)

Adapter developers never need to read `festival-tap/core`. Instead, driving adapters (such as the REST API in `festival-tap/ingress`) sit between two complementary, non-overlapping contracts:

```text
[ External Client / UI ]  <-- Swagger / OpenAPI (api-contract) -->  [ REST Adapter ]  <-- Java SPI (ports) -->  [ Domain Core ]
```

| Contract | Repository | Scope | What It Defines |
| :--- | :--- | :--- | :--- |
| **Protocol Contract** | `festival-tap/api-contract` | **Outer Wire (HTTP / JSON)** | URL paths, HTTP verbs, headers, JSON field names, wire types, and HTTP status codes. |
| **Application Contract** | `festival-tap/ports` | **Inner Hexagon Wall (Java)** | Use-case interfaces (`in`), outbound SPIs (`out`), command records, boundary DTOs, and transport-neutral `FestivalException` categories. |

- **Why both exist:** `api-contract` defines *what crosses the network*; `ports` defines *what crosses the hexagon boundary*. Neither duplicates the other—an inbound adapter translates `api-contract` wire payloads into `ports` commands, invokes a `ports.in` use case, and maps `ports` DTOs or `FestivalException` categories back into HTTP responses.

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
│   ├── PourSessionDto                # Immutable record representing a dispensing session
│   ├── TapDto                        # Immutable record representing tap state/metadata
│   ├── TapEventDto                   # Immutable record representing a recorded tap event
│   └── TapUsageReportDto             # Immutable record summarizing usage & billing metrics
├── exception
│   ├── FestivalException             # Base boundary exception carrying category & errorCode
│   ├── PortErrorCategory             # Transport-neutral classification (INVALID_INPUT, NOT_FOUND, CONFLICT, INTERNAL_ERROR)
│   ├── InvalidTapCommandException    # Structural command validation error (HTTP 400)
│   ├── TapNotFoundException          # Target tap resource missing (HTTP 404)
│   └── TapConflictException          # State transition or sequence conflict (HTTP 409)
├── in
│   ├── command                       # Passive command records enforcing structural presence/format
│   ├── TapCreationUseCase            # Inbound port for registering/creating taps
│   ├── TapEventIngressUseCase        # Inbound port for recording tap lifecycle/pour events
│   ├── TapListUseCase                # Inbound port for querying available taps
│   └── TapUsageReportFetchingUseCase # Inbound port for retrieving usage reports
└── out
    ├── PricingPort                   # Outbound SPI for beverage pricing lookup
    ├── TapEventFetchingPort          # Outbound SPI for reading append-only tap events
    ├── TapEventPublishingPort        # Outbound SPI for appending/publishing tap events
    ├── TapRegistryPort               # Outbound SPI for tap persistence & lookup
    └── TimeProviderPort              # Outbound SPI for deterministic clock access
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

### Example Pure-JDK REST Error Mapping

```java
public int toHttpStatus(FestivalException ex) {
    return switch (ex.category()) {
        case INVALID_INPUT  -> 400;
        case NOT_FOUND      -> 404;
        case CONFLICT       -> 409;
        case INTERNAL_ERROR -> 500;
    };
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
        <url>https://github.com</url>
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
- **Pushes to `main`:** Verifies and automatically publishes `ports-<version>.jar` to GitHub Packages (`https://github.com`) via `.github/workflows/ci.yml`.
