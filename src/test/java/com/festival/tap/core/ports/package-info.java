/**
 * Boundary contract test suite for the {@code festival-tap/ports} module.
 *
 * <p>Verifies only the contract invariants enforced at module entry and exit
 * points, leaving domain state transitions, persistence, and transport mapping
 * to downstream core and adapter modules:
 *
 * <ul>
 *   <li><strong>Command guards:</strong> {@code CreateTapCommand},
 *       {@code FetchUsageReportCommand}, and {@code TapEventCommand} reject
 *       missing, blank, or non-positive/non-finite inputs with
 *       {@code InvalidTapCommandException}.</li>
 *   <li><strong>DTO immutability:</strong> {@code TapUsageReportDto} rejects a
 *       {@code null} session list and defensively copies elements into an
 *       unmodifiable list, while {@code PourSessionDto} permits a {@code null}
 *       close timestamp for open sessions.</li>
 *   <li><strong>Exception classification:</strong> {@code FestivalException},
 *       {@code InvalidTapCommandException}, {@code TapNotFoundException}, and
 *       {@code TapConflictException} expose their expected
 *       {@code PortErrorCategory} and fall back to default or category-named
 *       error codes when omitted or blank.</li>
 *   <li><strong>Outbound port defaults:</strong> {@code PricingPort} and
 *       {@code TimeProviderPort} provide their expected default behaviors when
 *       unimplemented overrides are invoked.</li>
 * </ul>
 */
package com.festival.tap.core.ports;