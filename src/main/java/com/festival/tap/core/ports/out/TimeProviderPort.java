package com.festival.tap.core.ports.out;

import com.festival.tap.core.ports.in.TapUsageReportFetchingUseCase;

import java.time.Instant;

/**
 * <h1>Time Provider Port (Outbound – Infrastructure)</h1>
 *
 * <p>This port defines the contract for obtaining the current instant.
 * The core uses this abstraction to retrieve the snapshot time for reports,
 * avoiding a direct dependency on the system clock. This enables deterministic
 * testing.</p>
 *
 * <h2>Hexagonal Role</h2>
 * <p><b>Outbound (Driven) Port</b> – The core uses this port to get the current
 * time. Infrastructure adapters can provide custom implementations (e.g., a fixed
 * clock for testing). In production, the default implementation returns the real
 * system time.</p>
 *
 * <h2>Behavioural Contract</h2>
 * <ul>
 *   <li>Returns the current {@link Instant}.</li>
 *   <li>The default implementation returns {@link Instant#now()}.</li>
 *   <li>Implementations for testing may return a fixed instant.</li>
 * </ul>
 *
 * <h2>Business Risk if this Port Fails</h2>
 * <ul>
 *   <li><b>P0 – Non‑deterministic reports:</b> Without a consistent time source,
 *       reports for open sessions would be unpredictable. The default implementation
 *       avoids this by always returning a real timestamp.</li>
 *   <li><b>P1 – Test flakiness:</b> If the port cannot be mocked, integration
 *       tests would depend on the actual system clock. The port abstraction prevents
 *       that.</li>
 * </ul>
 *
 * @see TapUsageReportFetchingUseCase
 */
public interface TimeProviderPort {

    /**
     * Returns the current instant.
     *
     * <p>The default implementation returns {@link Instant#now()}, suitable for
     * production. Override this method in tests to provide a fixed timestamp.</p>
     *
     * @return the current instant (non‑null)
     */
    default Instant now() {
        return Instant.now();
    }
}