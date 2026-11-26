package com.festival.tap.core.ports.in.command;

import com.festival.tap.core.ports.dto.TapDto;
import com.festival.tap.core.ports.exception.InvalidTapCommandException;
import com.festival.tap.core.ports.in.TapCreationUseCase;

/**
 * Immutable application-boundary command carrying the required input to register a new tap dispenser.
 *
 * <p><strong>Contract Role ({@code ports} vs. {@code api-contract}):</strong>
 * Inbound driving adapters map external wire payloads defined in {@code festival-tap/api-contract}
 * (OpenAPI/Swagger) into this Java command before invoking {@link TapCreationUseCase}.
 * This record enforces structural presence and positive finite numeric bounds only.</p>
 *
 * @param flowVolume fixed flow rate of the tap in liters per second (must be finite and &gt; 0)
 * @see TapCreationUseCase
 * @see TapDto
 * @see InvalidTapCommandException
 */
public record CreateTapCommand(Double flowVolume) {

    /**
     * Compact constructor enforcing structural validation.
     *
     * @throws InvalidTapCommandException if {@code flowVolume} is {@code null}, non-finite, or &le; 0
     */
    public CreateTapCommand {
        if (flowVolume == null) {
            throw new InvalidTapCommandException("flowVolume is required");
        }
        if (!Double.isFinite(flowVolume) || flowVolume <= 0.0) {
            throw new InvalidTapCommandException("flowVolume must be a positive finite number, got: " + flowVolume);
        }
    }
}
