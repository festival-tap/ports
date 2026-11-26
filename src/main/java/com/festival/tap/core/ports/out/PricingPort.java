package com.festival.tap.core.ports.out;

import com.festival.tap.core.ports.dto.PourSessionDto;
import com.festival.tap.core.ports.in.TapUsageReportFetchingUseCase;

/**
 * Outbound (driven) SPI for retrieving the current beverage unit price per liter.
 *
 * <p><strong>Contract Role:</strong>
 * Isolates {@code festival-tap/core} from pricing configuration storage (such as in-memory
 * constants, environment variables, or cloud parameter stores). Driven adapters implement
 * this SPI without visibility into domain internals.</p>
 *
 * @see PourSessionDto
 * @see TapUsageReportFetchingUseCase
 */
public interface PricingPort {

    /**
     * Returns the current unit price of beer per liter.
     *
     * <p>Defaults to {@code 12.25} per liter for local/MVP execution; infrastructure adapters
     * may override this method to supply dynamic pricing.</p>
     *
     * @return positive unit price per liter
     */
    default double getPricePerLiter() {
        return 12.25;
    }
}
