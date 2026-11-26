package com.festival.tap.core.ports.in;

import com.festival.tap.core.ports.dto.TapDto;
import com.festival.tap.core.ports.exception.InvalidTapCommandException;
import com.festival.tap.core.ports.in.command.CreateTapCommand;
import com.festival.tap.core.ports.out.TapRegistryPort;

/**
 * Inbound (driving) port for registering a new beer tap dispenser asset.
 *
 * <p><strong>Contract Role ({@code ports} vs. {@code api-contract}):</strong>
 * Defines the Java application boundary invoked by driving adapters. External wire
 * routes, request/response JSON schemas, and HTTP status mappings are governed by
 * {@code festival-tap/api-contract} (OpenAPI/Swagger), while domain persistence and
 * identifier generation reside inside {@code festival-tap/core}.</p>
 *
 * @see CreateTapCommand
 * @see TapDto
 * @see TapRegistryPort
 * @see InvalidTapCommandException
 */
public interface TapCreationUseCase {

    /**
     * Creates and registers a new tap dispenser from the given command.
     *
     * @param command validated command containing the tap's fixed flow volume; never {@code null}
     * @return an immutable {@link TapDto} representing the newly registered dispenser
     * @throws InvalidTapCommandException if the command is {@code null} or structurally invalid
     */
    TapDto create(CreateTapCommand command);
}
