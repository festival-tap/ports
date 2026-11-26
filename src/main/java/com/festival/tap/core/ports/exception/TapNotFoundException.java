package com.festival.tap.core.ports.exception;

/**
 * Boundary exception thrown when a requested tap dispenser resource does not exist.
 *
 * <p><strong>Contract Role ({@code ports} vs. {@code api-contract}):</strong>
 * Exposed on the {@code ports} boundary with {@link PortErrorCategory#NOT_FOUND}
 * (default {@code errorCode = "TAP_NOT_FOUND"}) so driving adapters implementing
 * {@code festival-tap/api-contract} can translate missing resource lookups into
 * protocol-appropriate responses (e.g., HTTP {@code 404 Not Found}).</p>
 *
 * @see FestivalException
 * @see PortErrorCategory#NOT_FOUND
 */
public class TapNotFoundException extends FestivalException {

    public static final String DEFAULT_ERROR_CODE = "TAP_NOT_FOUND";

    public TapNotFoundException(String message) {
        super(message, PortErrorCategory.NOT_FOUND, DEFAULT_ERROR_CODE);
    }

    public TapNotFoundException(String message, Throwable cause) {
        super(message, PortErrorCategory.NOT_FOUND, DEFAULT_ERROR_CODE, cause);
    }
}
