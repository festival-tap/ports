package com.festival.tap.core.ports.out;

import com.festival.tap.core.ports.dto.TapEventDto;

import java.util.List;

/**
 * <h1>Tap Event Fetching Port (Outbound – Read Side)</h1>
 *
 * <p>This port defines the contract for retrieving immutable domain events from
 * the event store. It provides methods to query the current sequence number and
 * to stream all events of a tap in chronological order.</p>
 *
 * <h2>Hexagonal Role</h2>
 * <p><b>Outbound (Driven) Port</b> – The application core uses this port to
 * reconstruct state by replaying events and to obtain the current sequence number
 * for optimistic concurrency. Infrastructure implementations may use direct
 * database queries, in‑memory collections, or read‑optimised materialised views.</p>
 *
 * <h2>Method Contracts</h2>
 *
 * <h3>{@link #getCurrentSequenceNumber(String)}</h3>
 * <p>Returns the highest sequence number already persisted for the given tap.
 * If no events exist for the tap, returns {@code 0}. This value is used by the
 * write side to compute the next expected sequence number.</p>
 *
 * <h3>{@link #streamForTap(String)}</h3>
 * <p>Returns all events belonging to a tap, ordered <b>from oldest to newest</b>
 * (ascending by sequence number). This order is essential for deterministic
 * state rebuilding (e.g., applying events sequentially to an empty state).</p>
 *
 * <h2>Evolution Across Stages</h2>
 * <ul>
 *   <li><b>Stage‑1 (In‑Memory):</b> Direct access to a {@code List<TapEvent>}
 *       stored per tap, sorted by sequence number.</li>
 *   <li><b>Stage‑2 (PostgreSQL):</b> SQL query with {@code ORDER BY sequence_number ASC}
 *       and an index on {@code (tap_id, sequence_number)}. Returns all rows at once;
 *       for large streams, pagination may be added later.</li>
 *   <li><b>Stage‑3 (Materialised View):</b> Reads from an asynchronous projection
 *       (e.g., a Cassandra table or Elasticsearch index) built from Kafka events.
 *       Eventual consistency is acceptable; the interface remains unchanged.</li>
 * </ul>
 *
 * <h2>Business Risk if this Port Fails</h2>
 * <ul>
 *   <li><b>P0 – Incorrect state reconstruction:</b> If events are missing or
 *       returned in wrong order, the derived current status or aggregated reports
 *       become invalid, leading to wrong billing decisions and operational chaos.</li>
 *   <li><b>P0 – Concurrency bypass:</b> If {@code getCurrentSequenceNumber}
 *       returns stale or incorrect values, the write side may generate events
 *       with wrong sequence numbers, causing persistent conflicts or gaps in
 *       the event stream.</li>
 *   <li><b>P1 – Performance degradation:</b> Without proper indexing or
 *       pagination, reading hundreds or thousands of events per tap may cause
 *       slow responses and database load.</li>
 * </ul>
 *
 * @see TapEventPublishingPort
 */
public interface TapEventFetchingPort {

    /**
     * Retrieves the current (highest) sequence number for a given tap.
     *
     * <p>If the tap has no events yet, returns {@code 0}. The returned value
     * can be used by the caller to compute the next sequence number as
     * {@code current + 1}.</p>
     *
     * <p>The method must be thread‑safe and reflect the latest persisted events,
     * even if they were appended concurrently.</p>
     *
     * @param tapId the unique identifier of the tap (non‑null, non‑blank)
     * @return the highest sequence number persisted for the tap, or {@code 0} if none
     * @throws IllegalArgumentException if {@code tapId} is null or blank
     */
    long getCurrentSequenceNumber(String tapId);

    /**
     * Returns all events for a tap in chronological order (oldest first).
     *
     * <p>The returned list is immutable (or a defensive copy). The order must
     * be strictly ascending by the {@code sequenceNumber} field of each event.
     * If there are no events, an empty list is returned.</p>
     *
     * <p>Implementations should ensure that the full event stream can be retrieved
     * efficiently for reasonable sizes (e.g., up to a few thousand events). For
     * larger streams, future versions may introduce pagination or streaming APIs.
     * The current MVP does not require pagination.</p>
     *
     * @param tapId the unique identifier of the tap (non‑null, non‑blank)
     * @return an immutable list of events ordered from oldest to newest; never {@code null}
     * @throws IllegalArgumentException if {@code tapId} is null or blank
     */
    List<TapEventDto> streamForTap(String tapId);
}