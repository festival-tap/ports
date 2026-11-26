package com.festival.tap.core.ports.dto;

import com.festival.tap.core.ports.in.TapCreationUseCase;
import com.festival.tap.core.ports.in.TapListUseCase;
import com.festival.tap.core.ports.out.TapRegistryPort;

/**
 * Passive boundary transfer object representing a physical beer tap dispenser
 * configuration across {@code festival-tap/ports} boundaries.
 *
 * <p><strong>Contract Role ({@code ports} vs. {@code api-contract}):</strong>
 * Represents static tap metadata exchanged between {@code festival-tap/core} and
 * adapters. Driving adapters map this record into the external JSON wire schemas
 * defined in {@code festival-tap/api-contract} (OpenAPI/Swagger), keeping wire
 * serialization annotations and field-naming conventions out of the hexagon wall.</p>
 *
 * @param id         unique identifier of the dispenser
 * @param flowVolume fixed flow rate in liters per second
 * @see TapCreationUseCase
 * @see TapListUseCase
 * @see TapRegistryPort
 */
public record TapDto(
        String id,
        double flowVolume
) {}
