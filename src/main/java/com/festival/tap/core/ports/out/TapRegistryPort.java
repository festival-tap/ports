package com.festival.tap.core.ports.out;

import com.festival.tap.core.ports.dto.TapDto;
import com.festival.tap.core.ports.in.TapCreationUseCase;
import com.festival.tap.core.ports.in.TapEventIngressUseCase;

import java.util.List;
import java.util.Optional;

/**
 * Outbound (driven) SPI for storing and retrieving static tap dispenser configurations.
 *
 * <p><strong>Contract Role:</strong>
 * Isolates {@code festival-tap/core} from configuration persistence implementations (such as
 * in-memory registries or DynamoDB state stores).</p>
 *
 * @see TapDto
 * @see TapCreationUseCase
 * @see TapEventIngressUseCase
 */
public interface TapRegistryPort {

    /**
     * Stores a tap configuration in the registry.
     *
     * @param tap immutable tap configuration to store; must not be {@code null}
     * @throws IllegalArgumentException if {@code tap} is {@code null}
     */
    void save(TapDto tap);

    /**
     * Retrieves a tap configuration by its unique identifier.
     *
     * @param id tap identifier (non-null, non-blank)
     * @return an {@link Optional} containing the {@link TapDto} if found, otherwise empty
     * @throws IllegalArgumentException if {@code id} is {@code null} or blank
     */
    Optional<TapDto> findById(String id);

    /**
     * Returns an immutable list of all registered tap configurations.
     *
     * @return list of all {@link TapDto} records; never {@code null} (empty if none)
     */
    List<TapDto> findAll();

    /**
     * Checks whether a tap with the given identifier exists in the registry.
     *
     * @param id tap identifier (non-null, non-blank)
     * @return {@code true} if a tap with the given ID exists, otherwise {@code false}
     * @throws IllegalArgumentException if {@code id} is {@code null} or blank
     */
    boolean exists(String id);
}
