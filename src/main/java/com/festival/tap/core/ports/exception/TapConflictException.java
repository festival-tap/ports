package com.festival.tap.core.ports.exception;

/**
 * Boundary exception thrown when an operation conflicts with the current operational state
 * or event sequence of a tap dispenser.
 *
 * <p><strong>Contract Role ({@code ports} vs. {@code api-contract}):</strong>
 * Exposed on the {@code ports} boundary with {@link PortErrorCategory#CONFLICT}
 * (default {@code errorCode = "TAP_CONFLICT"}, or domain-specific codes such as
 * {@code TAP_ALREADY_OPEN}, {@code TAP_ALREADY_CLOSED}, and {@code SEQUENCE_CONFLICT})
 * so driving adapters implementing {@code festival-tap/api-contract} can return conflict
 * responses (e.g., HTTP {@code 409 Conflict}) and forward specific error codes in the
 * wire payload without depending on {@code festival-tap/core} domain exception subclasses.</p>
 *
 * @see FestivalException
 * @see PortErrorCategory#CONFLICT
 */
public class TapConflictException extends FestivalException {

    public static final String DEFAULT_ERROR_CODE = "TAP_CONFLICT";

    public TapConflictException(String message) {
        this(message, DEFAULT_ERROR_CODE, null);
    }

    public TapConflictException(String message, String errorCode) {
        this(message, errorCode, null);
    }

    public TapConflictException(String message, Throwable cause) {
        this(message, DEFAULT_ERROR_CODE, cause);
    }

    public TapConflictException(String message, String errorCode, Throwable cause) {
        super(
                message,
                PortErrorCategory.CONFLICT,
                (errorCode == null || errorCode.isBlank()) ? DEFAULT_ERROR_CODE : errorCode,
                cause
        );
    }
}
