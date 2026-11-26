/**
 * Defines the dependency-free contract and API surface of the {@code festival-tap}
 * Hexagonal Architecture.
 *
 * <p>This JPMS module compiles strictly against {@code java.base} with zero framework,
 * serialization, or cloud SDK dependencies. It establishes the shared boundary between
 * the pure domain logic ({@code festival-tap/core}) and external adapters such as
 * {@code festival-tap/persistence}, {@code festival-tap/ingress}, and REST/web
 * adapters—allowing any adapter developer to implement and compile against this
 * module without compile-time visibility into domain internals.</p>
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
 *       this module and translate {@code FestivalException} categories/codes into
 *       transport-specific responses (such as HTTP status codes) without downcasting
 *       to {@code core} subtypes.</li>
 * </ul>
 */
module com.festivaltap.core.ports {
        exports com.festival.tap.core.ports.dto;
        exports com.festival.tap.core.ports.exception;
        exports com.festival.tap.core.ports.in;
        exports com.festival.tap.core.ports.in.command;
        exports com.festival.tap.core.ports.out;
}