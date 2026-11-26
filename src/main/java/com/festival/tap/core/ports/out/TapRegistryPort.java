package com.festival.tap.core.ports.out;

import com.festival.tap.core.ports.dto.TapDto;
import com.festival.tap.core.ports.in.TapCreationUseCase;
import com.festival.tap.core.ports.in.TapEventIngressUseCase;

import java.util.List;
import java.util.Optional;

/**
 * <h1>Tap Registry Port (Outbound – Configuration Storage)</h1>
 *
 * <p>This port defines the contract for storing and retrieving the static
 * configuration of tap dispensers. Unlike the event store, which records
 * operational history (open/close events), the registry holds immutable
 * attributes: the tap’s unique identifier and its fixed flow volume
 * (litres per second).</p>
 *
 * <h2>Hexagonal Role</h2>
 * <p><b>Outbound (Driven) Port</b> – The core uses this port to persist
 * tap configurations when a new dispenser is created and to fetch them
 * when validating commands (e.g., check existence, retrieve flow volume).
 * Infrastructure adapters (in‑memory, JPA, etc.) implement this interface.</p>
 *
 * <h2>Relationship with the Event Store</h2>
 * <p>The registry is independent of the event store. A tap may exist in the
 * registry without any events (brand new dispenser). Conversely, the event
 * store may contain events for a tap that no longer exists in the registry
 * (should not happen under normal operation). The registry is the source
 * of truth for static configuration; the event store is the source of truth
 * for operational state.</p>
 *
 * <h2>Behavioural Contract</h2>
 * <ul>
 *   <li><b>Save:</b> Stores a tap configuration. If a tap with the same ID
 *       already exists, the behaviour is implementation‑defined (typically
 *       overwrites or throws). In our domain, IDs are generated randomly,
 *       so collisions are extremely unlikely.</li>
 *   <li><b>Find by ID:</b> Returns an {@link Optional} containing the tap
 *       if present, or empty if not found.</li>
 *   <li><b>Find all:</b> Returns a list of all registered taps, never
 *       {@code null} (empty list if none).</li>
 *   <li><b>Exists:</b> Checks whether a tap with the given ID is present.</li>
 * </ul>
 *
 * <h2>Evolution Across Stages</h2>
 * <ul>
 *   <li><b>Stage‑1 (In‑Memory):</b> Implemented using a
 *       {@link java.util.concurrent.ConcurrentHashMap}.</li>
 *   <li><b>Stage‑2 (PostgreSQL):</b> Implemented with a JPA repository
 *       and a {@code dispenser_configs} table.</li>
 *   <li><b>Stage‑3 (Cloud):</b> May be backed by a distributed cache or
 *       a read‑model populated from events (though configuration rarely
 *       changes).</li>
 * </ul>
 *
 * <h2>Business Risk if this Port Fails</h2>
 * <ul>
 *   <li><b>P0 – Missing tap:</b> If {@code findById} returns empty for an
 *       existing tap, the core will return 404 Not Found, blocking legitimate
 *       commands.</li>
 *   <li><b>P0 – Duplicate IDs:</b> If the registry allows duplicate IDs,
 *       command validation may retrieve the wrong configuration, leading
 *       to incorrect flow volume calculations and billing errors.</li>
 *   <li><b>P1 – Lost configuration:</b> If {@code save} fails silently,
 *       a newly created dispenser will not be accessible, causing 404 errors
 *       for subsequent commands.</li>
 * </ul>
 *
 * @see TapDto
 * @see TapCreationUseCase
 * @see TapEventIngressUseCase
 */
public interface TapRegistryPort {

    /**
     * Stores a tap configuration in the registry.
     *
     * <p>If a tap with the same ID already exists, the behaviour depends on
     * the implementation. In the current design, IDs are generated randomly,
     * so collisions are ignored (the implementation may overwrite or throw,
     * but neither should happen in practice).</p>
     *
     * @param tap the immutable tap configuration to store; must not be {@code null}
     * @throws IllegalArgumentException if {@code tap} is {@code null}
     */
    void save(TapDto tap);

    /**
     * Retrieves a tap configuration by its unique identifier.
     *
     * @param id the tap identifier (non‑null, non‑blank)
     * @return an {@link Optional} containing the tap if found, otherwise empty
     * @throws IllegalArgumentException if {@code id} is {@code null} or blank
     */
    Optional<TapDto> findById(String id);

    /**
     * Returns all registered tap configurations.
     *
     * <p>The returned list is immutable (or a defensive copy). The order is
     * not guaranteed.</p>
     *
     * @return a list of all taps; never {@code null} (empty list if none)
     */
    List<TapDto> findAll();

    /**
     * Checks whether a tap with the given identifier exists in the registry.
     *
     * @param id the tap identifier (non‑null, non‑blank)
     * @return {@code true} if a tap with the given ID exists, otherwise {@code false}
     * @throws IllegalArgumentException if {@code id} is {@code null} or blank
     */
    boolean exists(String id);
}