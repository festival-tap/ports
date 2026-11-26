package com.festival.tap.core.ports.in.command;

import com.festival.tap.core.ports.exception.InvalidTapCommandException;
import com.festival.tap.core.ports.in.TapEventIngressUseCase;

import java.time.Instant;

/**
 * Immutable application-boundary command representing a request to change the operational
 * state of a tap dispenser.
 *
 * <p><strong>Contract Role ({@code ports} vs. {@code api-contract}):</strong>
 * Inbound driving adapters map external wire requests defined in {@code festival-tap/api-contract}
 * (OpenAPI/Swagger)—where allowed protocol values (e.g., {@code "open"}, {@code "close"})
 * are specified—into this Java command before invoking {@link TapEventIngressUseCase}.
 * This record enforces non-null/non-blank structural presence only; domain action validity
 * and state-transition invariants are enforced inside {@code festival-tap/core}.</p>
 *
 * @param eventId    unique identifier for idempotency (non-null, non-blank)
 * @param tapId      identifier of the target tap (non-null, non-blank)
 * @param status     requested operational state value (non-null, non-blank)
 * @param occurredAt UTC timestamp of the state change (non-null)
 * @see TapEventIngressUseCase
 * @see InvalidTapCommandException
 */
public record TapEventCommand(
        String eventId,
        String tapId,
        String status,
        Instant occurredAt
) {

    /**
     * Compact constructor enforcing structural validation.
     *
     * @throws InvalidTapCommandException if any required field is {@code null} or blank
     */
    public TapEventCommand {
        if (eventId == null || eventId.isBlank()) {
            throw new InvalidTapCommandException("eventId must not be null or blank");
        }
        if (tapId == null || tapId.isBlank()) {
            throw new InvalidTapCommandException("tapId must not be null or blank");
        }
        if (status == null || status.isBlank()) {
            throw new InvalidTapCommandException("status must not be null or blank");
        }
        if (occurredAt == null) {
            throw new InvalidTapCommandException("occurredAt must not be null");
        }
    }
}
