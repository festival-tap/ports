package com.festival.tap.core.ports.out;

import com.festival.tap.core.ports.dto.TapEventDto;

import java.util.List;

/**
 * Outbound (driven) SPI for reading immutable tap domain events and stream sequence numbers.
 *
 * <p><strong>Contract Role:</strong>
 * Isolates {@code festival-tap/core} from event-store technology details (such as in-memory
 * stores or DynamoDB event streams).</p>
 *
 * @see TapEventDto
 * @see TapEventPublishingPort
 */
public interface TapEventFetchingPort {

    /**
     * Retrieves the highest persisted sequence number for the given tap, or {@code 0} if none exist.
     *
     * @param tapId unique identifier of the tap (non-null, non-blank)
     * @return highest persisted sequence number, or {@code 0} if the tap has no events
     * @throws IllegalArgumentException if {@code tapId} is {@code null} or blank
     */
    long getCurrentSequenceNumber(String tapId);

    /**
     * Returns all persisted events for a tap ordered strictly ascending by {@code sequenceNumber}.
     *
     * @param tapId unique identifier of the tap (non-null, non-blank)
     * @return immutable list of {@link TapEventDto} ordered oldest to newest; never {@code null}
     * @throws IllegalArgumentException if {@code tapId} is {@code null} or blank
     */
    List<TapEventDto> streamForTap(String tapId);
}
