package com.festival.tap.core.ports.in;

import com.festival.tap.core.ports.dto.TapEventDto;
import com.festival.tap.core.ports.exception.InvalidTapCommandException;
import com.festival.tap.core.ports.exception.TapConflictException;
import com.festival.tap.core.ports.exception.TapNotFoundException;
import com.festival.tap.core.ports.in.command.TapEventCommand;
import com.festival.tap.core.ports.out.TapEventFetchingPort;
import com.festival.tap.core.ports.out.TapEventPublishingPort;
import com.festival.tap.core.ports.out.TapRegistryPort;

/**
 * Inbound (driving) port for processing operational state-transition commands on a tap dispenser.
 *
 * <p><strong>Contract Role ({@code ports} vs. {@code api-contract}):</strong>
 * Defines the Java application boundary for tap state transitions. Driving adapters map
 * incoming protocol payloads specified in {@code festival-tap/api-contract} (OpenAPI/Swagger)
 * into {@link TapEventCommand} instances and translate thrown boundary exceptions into
 * transport responses. Allowed domain actions and state-machine invariants are enforced
 * inside {@code festival-tap/core}.</p>
 *
 * @see TapEventCommand
 * @see TapEventDto
 * @see TapRegistryPort
 * @see TapEventFetchingPort
 * @see TapEventPublishingPort
 * @see InvalidTapCommandException
 * @see TapNotFoundException
 * @see TapConflictException
 */
public interface TapEventIngressUseCase {

    /**
     * Processes a tap state-transition command and appends a new immutable {@link TapEventDto}
     * when permitted by domain rules.
     *
     * @param command ingress payload containing event ID, tap ID, desired status, and timestamp;
     *                never {@code null}
     * @throws InvalidTapCommandException if the command is {@code null} or carries an unrecognized status
     * @throws TapNotFoundException       if the target tap ID does not exist in the registry
     * @throws TapConflictException       if the transition conflicts with current tap state
     *                                    (e.g., {@code TAP_ALREADY_OPEN}, {@code TAP_ALREADY_CLOSED})
     *                                    or an optimistic concurrency conflict occurs ({@code SEQUENCE_CONFLICT})
     */
    void registerTapState(TapEventCommand command);
}
