package com.festival.tap.core.ports.out;

import com.festival.tap.core.ports.dto.TapEventDto;
import com.festival.tap.core.ports.exception.TapConflictException;

/**
 * Outbound (driven) SPI for atomically appending immutable domain events to a tap's event stream
 * with optimistic concurrency control.
 *
 * <p><strong>Contract Role:</strong>
 * Isolates {@code festival-tap/core} from persistence concurrency mechanics. Driven adapters
 * translate storage-level conditional check failures or duplicate event IDs into
 * {@link TapConflictException} (e.g., with {@code errorCode = "SEQUENCE_CONFLICT"}).</p>
 *
 * @see TapEventDto
 * @see TapEventFetchingPort
 * @see TapConflictException
 */
public interface TapEventPublishingPort {

    /**
     * Atomically appends an immutable domain event if the store's current sequence number for
     * the target tap equals {@code expectedSequenceNumber - 1}.
     *
     * @param event                  immutable domain event to append (non-null)
     * @param expectedSequenceNumber expected next unused 1-based sequence number
     * @throws TapConflictException     if {@code expectedSequenceNumber} does not match the actual
     *                                  next sequence number, or if an event with the same
     *                                  {@code eventId} already exists
     * @throws IllegalArgumentException if {@code event} is {@code null} or
     *                                  {@code expectedSequenceNumber} is less than {@code 1}
     */
    void append(TapEventDto event, long expectedSequenceNumber);
}
