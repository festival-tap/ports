package com.festival.tap.core.ports.out;

import com.festival.tap.core.ports.dto.PourSessionDto;
import com.festival.tap.core.ports.in.TapUsageReportFetchingUseCase;

/**
 * <h1>Pricing Port (Outbound – Configuration)</h1>
 *
 * <p>This port defines the contract for retrieving the current price of beer
 * per litre. The price is a system‑wide configuration that may be set by an
 * administrator and can change over time (e.g., different prices for different
 * events or promotions). In Stage‑1 (MVP), a fixed default price is used;
 * later stages may read the price from a database or configuration service.</p>
 *
 * <h2>Hexagonal Role</h2>
 * <p><b>Outbound (Driven) Port</b> – The core uses this port to obtain the
 * current price when calculating the total cost of a pour session. Infrastructure
 * adapters provide concrete implementations (e.g., in‑memory constant, database
 * lookup, remote configuration service).</p>
 *
 * <h2>Behavioural Contract</h2>
 * <ul>
 *   <li>Returns the price in euros per litre (€/L).</li>
 *   <li>The price is always a positive number.</li>
 *   <li>The default implementation returns a fixed value of {@code 12.25} €/L,
 *       suitable for Stage‑1 MVP.</li>
 *   <li>Implementations for Stage‑2 and beyond may read the price from an
 *       external source (e.g., database table, environment variable).</li>
 * </ul>
 *
 * <h2>Business Risk if this Port Fails</h2>
 * <ul>
 *   <li><b>P0 – Zero or negative price:</b> If the price is incorrectly configured
 *       as zero or negative, revenue calculations would become zero or negative,
 *       leading to incorrect billing and financial reports.</li>
 *   <li><b>P1 – Missing price:</b> If the implementation cannot retrieve the price
 *       (e.g., database unavailable), the use case should fall back to a sensible
 *       default or throw an exception. The default method avoids this risk in Stage‑1.</li>
 * </ul>
 *
 * @see PourSessionDto
 * @see TapUsageReportFetchingUseCase
 */
public interface PricingPort {

    /**
     * Returns the current price per litre of beer in euros.
     *
     * <p>The default implementation returns {@code 12.25} €/L, which is the
     * default price used in the MVP (Stage‑1). Override this method in
     * infrastructure adapters for dynamic pricing.</p>
     *
     * @return the price in euros per litre (positive number)
     */
    default double getPricePerLiter() {
        return 12.25;
    }
}
