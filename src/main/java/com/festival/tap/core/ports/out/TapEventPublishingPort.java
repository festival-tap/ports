package com.festival.tap.core.ports.out;


import com.festival.tap.core.ports.dto.TapEventDto;

/**
 * <h1>Tap Event Publishing Port (Outbound – Write Side)</h1>
 *
 * <p>This port defines the contract for appending immutable domain events to the
 * event store. It is responsible for strict append‑only persistence with
 * optimistic concurrency control.</p>
 *
 * <h2>Hexagonal Role</h2>
 * <p><b>Outbound (Driven) Port</b> – The application core uses this port to
 * persist domain facts after business rules have been validated. The infrastructure
 * layer provides concrete implementations (in‑memory, PostgreSQL, Kafka + DB).</p>
 *
 * <h2>Method Contract – {@link #append(TapEventDto, long)}</h2>
 * <ul>
 *   <li><b>Preconditions:</b> The event’s {@code eventId} must be globally unique,
 *       {@code tapId} non‑null, {@code sequenceNumber} must equal
 *       {@code expectedSequenceNumber}.</li>
 *   <li><b>Postconditions:</b> The event is durably stored and becomes part of the
 *       immutable history of the tap. Subsequent reads will include this event.</li>
 *   <li><b>Concurrency:</b> The method performs a compare‑and‑set operation on the
 *       sequence number of the tap. If the expected sequence number does not match
 *       the current next sequence number, a {@link SequenceConflictException} is
 *       thrown. The caller must then re‑fetch the current state and retry.</li>
 *   <li><b>Idempotency:</b> Repeating the same {@code append} call with the exact
 *       same {@code TapEvent} (same {@code eventId}) must have no effect
 *       (idempotent). The store must reject duplicate {@code eventId} with a
 *       {@link SequenceConflictException} (or a dedicated exception).</li>
 * </ul>
 *
 * <h2>Evolution Across Stages</h2>
 * <ul>
 *   <li><b>Stage‑1 (In‑Memory):</b> Implemented using {@code ConcurrentHashMap}
 *       for events and sequence numbers. Atomic compare‑and‑set via {@code
 *       AtomicLong}.</li>
 *   <li><b>Stage‑2 (PostgreSQL):</b> Uses database table with unique constraints
 *       on {@code (tap_id, sequence_number)} and {@code (event_id)}. The append
 *       is an {@code INSERT} with a conditional check or {@code ON CONFLICT}.</li>
 *   <li><b>Stage‑3 (Kafka + Materialised Views):</b> The write side may use a
 *       lightweight database for sequence numbers and idempotency, while the event
 *       payload is published to Kafka. The port interface remains unchanged.</li>
 * </ul>
 *
 * <h2>Business Risk if this Port Fails</h2>
 * <ul>
 *   <li><b>P0 – Event loss:</b> If events are not persisted, the system loses
 *       the audit trail and cannot reconstruct state. Revenue and usage data become
 *       permanently inconsistent.</li>
 *   <li><b>P0 – Duplicate events:</b> Without idempotency, the same event may be
 *       appended twice, corrupting state and financial calculations.</li>
 *   <li><b>P0 – Concurrency corruption:</b> Without sequence checks, concurrent
 *       appends could produce out‑of‑order events, breaking the deterministic
 *       reduction of event streams.</li>
 * </ul>
 *
 * @see TapEventFetchingPort
 * @see SequenceConflictException
 */
public interface TapEventPublishingPort {

    /**
     * Atomically appends an immutable domain event to the tap’s event stream.
     *
     * <p>The event is only persisted if the event store’s current sequence number
     * for the given tap equals {@code expectedSequenceNumber - 1} (i.e., the
     * {@code expectedSequenceNumber} is the next unused sequence number).</p>
     *
     * <p>If the check passes, the event is stored with its embedded
     * {@code sequenceNumber}. If another concurrent append advanced the sequence
     * number in the meantime, a {@link SequenceConflictException} is thrown and
     * the event is not stored.</p>
     *
     * <p>Additionally, if an event with the same {@code eventId} already exists,
     * the method must also throw {@code SequenceConflictException} (or a more
     * specific exception) to maintain idempotency.</p>
     *
     * @param event                     the immutable domain event to append; must have
     *                                  a {@code sequenceNumber} equal to the
     *                                  expected next sequence number for the tap
     * @param expectedSequenceNumber    the sequence number that the caller expects
     *                                  to be the next unused sequence number
     *                                  (i.e., current sequence number + 1)
     * @throws SequenceConflictException if the expected sequence number does not
     *                                   match the actual next sequence number, or
     *                                   if an event with the same {@code eventId}
     *                                   already exists
     * @throws IllegalArgumentException if the event is {@code null} or the
     *                                  expected sequence number is less than 1
     */
    void append(TapEventDto event, long expectedSequenceNumber);
}