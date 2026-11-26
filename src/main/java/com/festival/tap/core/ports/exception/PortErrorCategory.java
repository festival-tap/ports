package com.festival.tap.core.ports.exception;

/**
 * Transport-neutral error classifications exposed across the {@code festival-tap/ports}
 * hexagonal boundary.
 *
 * <p><strong>Contract Role ({@code ports} vs. {@code api-contract}):</strong>
 * Decouples domain failure semantics from wire protocols while giving driving adapters
 * a closed, exhaustive set of categories to map into protocol-specific status codes
 * defined in {@code festival-tap/api-contract} (e.g., HTTP {@code 400}, {@code 404},
 * {@code 409}, and {@code 500}).</p>
 *
 * @see FestivalException
 */
public enum PortErrorCategory {
    INVALID_INPUT,
    NOT_FOUND,
    CONFLICT,
    INTERNAL_ERROR
}
