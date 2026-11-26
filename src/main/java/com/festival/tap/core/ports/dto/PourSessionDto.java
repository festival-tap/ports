package com.festival.tap.core.ports.dto;

import com.festival.tap.core.ports.in.TapUsageReportFetchingUseCase;
import com.festival.tap.core.ports.out.PricingPort;

import java.time.Instant;

/**
 * Passive boundary transfer object representing a single beer dispensing session
 * across {@code festival-tap/ports} boundaries.
 *
 * <p><strong>Contract Role ({@code ports} vs. {@code api-contract}):</strong>
 * Exposes calculated session boundaries and pricing inputs from {@code festival-tap/core}
 * to driving adapters. Adapters translate this record into the external usage-session
 * JSON schema specified in {@code festival-tap/api-contract} (OpenAPI/Swagger).</p>
 *
 * @param tapId         unique identifier of the beer tap dispenser
 * @param tapFlowVolume configured flow rate of the tap in liters per second
 * @param openedAt      UTC timestamp when the pour session started
 * @param closedAt      UTC timestamp when the pour session ended, or {@code null} if still open
 * @param beerPrice     unit price of beer per liter
 * @see TapUsageReportDto
 * @see TapUsageReportFetchingUseCase
 * @see PricingPort
 */
public record PourSessionDto(
        String tapId,
        double tapFlowVolume,
        Instant openedAt,
        Instant closedAt,
        double beerPrice
) {}
