package com.festival.tap.core.ports.dto;

import com.festival.tap.core.ports.in.TapEventIngressUseCase;
import com.festival.tap.core.ports.out.TapEventFetchingPort;
import com.festival.tap.core.ports.out.TapEventPublishingPort;

import java.time.Instant;
import java.util.UUID;

/**
 * Passive boundary transfer object representing an immutable tap operational state-transition
 * event across {@code festival-tap/ports} boundaries.
 *
 * <p><strong>Contract Role ({@code ports} vs. {@code api-contract}):</strong>
 * Carries recorded event facts between {@code festival-tap/core} and persistence or
 * messaging adapters. Any external wire representation of tap events is governed by
 * {@code festival-tap/api-contract} (OpenAPI/Swagger), while domain status semantics
 * remain encapsulated inside {@code festival-tap/core}.</p>
 *
 * @param sequenceNumber 1-based position of this event within the tap's event stream
 * @param eventId        globally unique identifier for this event instance
 * @param tapId          business identifier of the tap asset
 * @param status         recorded operational state value (e.g., {@code "open"} or {@code "close"})
 * @param occurredAt     UTC timestamp when the event was committed
 * @see TapEventIngressUseCase
 * @see TapEventFetchingPort
 * @see TapEventPublishingPort
 */
public record TapEventDto(
        long sequenceNumber,
        UUID eventId,
        String tapId,
        String status,
        Instant occurredAt
) {}
