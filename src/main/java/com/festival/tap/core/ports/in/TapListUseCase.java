package com.festival.tap.core.ports.in;

import com.festival.tap.core.ports.dto.TapDto;
import com.festival.tap.core.ports.out.TapRegistryPort;

import java.util.List;

/**
 * Inbound (driving) port for querying all registered beer tap dispenser configurations.
 *
 * <p><strong>Contract Role ({@code ports} vs. {@code api-contract}):</strong>
 * Exposes static tap metadata across the Java application boundary. Driving adapters map
 * the returned {@link TapDto} records into the response wire schema defined in
 * {@code festival-tap/api-contract} (OpenAPI/Swagger).</p>
 *
 * @see TapDto
 * @see TapRegistryPort
 */
public interface TapListUseCase {

    /**
     * Returns an immutable list of all registered tap configurations.
     *
     * @return read-only list of {@link TapDto} records; never {@code null} (empty if none exist)
     */
    List<TapDto> findAll();
}
