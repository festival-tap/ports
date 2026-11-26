package com.festival.tap.core.ports.out;

import com.festival.tap.core.ports.in.TapUsageReportFetchingUseCase;

import java.time.Instant;

/**
 * Outbound (driven) SPI for obtaining the current UTC instant.
 *
 * <p><strong>Contract Role:</strong>
 * Decouples {@code festival-tap/core} from {@link Instant#now()} so time-sensitive domain logic
 * and report snapshots remain deterministic under test.</p>
 *
 * @see TapUsageReportFetchingUseCase
 */
public interface TimeProviderPort {

    /**
     * Returns the current UTC instant.
     *
     * <p>Defaults to {@link Instant#now()}; test adapters may override this method to return
     * a fixed or controllable clock.</p>
     *
     * @return current {@link Instant}; never {@code null}
     */
    default Instant now() {
        return Instant.now();
    }
}
