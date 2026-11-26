package com.festival.tap.core.ports.dto;

import java.time.Instant;
import java.util.UUID;

/**
 * Passive boundary transfer object representing an immutable tap operational state
 * transition event across hexagonal ports.
 *
 * @param sequenceNumber 1-based position of this event within the tap's event stream
 * @param eventId        globally unique identifier for this event instance
 * @param tapId          business identifier of the tap asset
 * @param status         operational state value (for example, {@code "OPEN"} or {@code "CLOSED"})
 * @param occurredAt     UTC timestamp when the event was committed
 */
public record TapEventDto(
        long sequenceNumber,
        UUID eventId,
        String tapId,
        String status,
        Instant occurredAt
) {}