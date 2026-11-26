/**
 * Defines the dependency-free inner Java boundary contract of the {@code festival-tap}
 * Hexagonal Architecture.
 *
 * <p>This JPMS module compiles strictly against {@code java.base} with zero framework,
 * serialization, or cloud SDK dependencies. It establishes the shared Java SPI between
 * pure domain logic ({@code festival-tap/core}) and external adapters ({@code festival-tap/ingress},
 * {@code festival-tap/persistence}, {@code festival-tap/adapters}).</p>
 *
 * <h2>Complementary Contracts</h2>
 * <p>Driving adapters (such as REST APIs) require zero compile-time visibility into
 * {@code festival-tap/core}. Instead, they pair this module (the inner Java application
 * contract) with {@code festival-tap/api-contract} (the outer OpenAPI/Swagger wire protocol)
 * to translate external network payloads into boundary commands and DTOs.</p>
 *
 * <h2>Exported Packages</h2>
 * <ul>
 *   <li>{@link com.festival.tap.core.ports.dto} — Passive boundary DTO records
 *       ({@code TapDto}, {@code TapEventDto}, {@code PourSessionDto},
 *       {@code TapUsageReportDto}).</li>
 *   <li>{@link com.festival.tap.core.ports.exception} — Transport-neutral boundary
 *       exceptions ({@code FestivalException}, {@code InvalidTapCommandException},
 *       {@code TapNotFoundException}, {@code TapConflictException}) and
 *       {@code PortErrorCategory} classifications enabling adapters to map error
 *       responses without importing {@code core} domain exceptions.</li>
 *   <li>{@link com.festival.tap.core.ports.in} — Inbound driving use-case interfaces
 *       for tap creation, event ingress, listing, and usage reporting.</li>
 *   <li>{@link com.festival.tap.core.ports.in.command} — Immutable command records
 *       enforcing structural boundary validation before entering the domain.</li>
 *   <li>{@link com.festival.tap.core.ports.out} — Outbound driven port interfaces for
 *       tap persistence, event fetching/publishing, pricing, and time provision.</li>
 * </ul>
 *
 * <h2>Module Isolation &amp; Split-Package Rules</h2>
 * <ul>
 *   <li><strong>No split packages:</strong> {@code festival-tap/core} and adapter
 *       modules must never define classes inside {@code com.festival.tap.core.ports.*}.
 *       Domain models, value objects, and domain-specific exceptions belong under
 *       distinct packages in {@code core} (e.g., {@code com.festival.tap.core.domain.*}).</li>
 *   <li><strong>Adapter independence:</strong> Driving adapters depend solely on
 *       this module (plus {@code api-contract} for wire schemas) and translate
 *       {@code FestivalException} categories/codes into transport responses without
 *       downcasting to {@code core} subtypes.</li>
 * </ul>
 */
module com.festivaltap.core.ports {
        exports com.festival.tap.core.ports.dto;
        exports com.festival.tap.core.ports.exception;
        exports com.festival.tap.core.ports.in;
        exports com.festival.tap.core.ports.in.command;
        exports com.festival.tap.core.ports.out;
}
