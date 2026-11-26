package com.festival.tap.core.ports.dto;

import java.time.Instant;

/**
 * Passive boundary transfer object representing a beer dispensing session across
 * hexagonal ports.
 *
 * @param tapId         unique identifier of the beer tap dispenser
 * @param tapFlowVolume configured flow rate of the tap in liters per second
 * @param openedAt      UTC timestamp when the pour session started
 * @param closedAt      UTC timestamp when the pour session ended, or {@code null} if still open
 * @param beerPrice     unit price of beer per liter
 */
public record PourSessionDto(
        String tapId,
        double tapFlowVolume,
        Instant openedAt,
        Instant closedAt,
        double beerPrice
) {}