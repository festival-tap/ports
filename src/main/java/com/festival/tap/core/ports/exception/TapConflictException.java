package com.festival.tap.core.ports.exception;


/**
 * Boundary exception thrown when an operation conflicts with the current state
 * or event sequence of a tap dispenser.
 *
 * <p>Exposed on the {@code ports} surface with {@link PortErrorCategory#CONFLICT}
 * so external adapters (such as REST) can map conflict responses (e.g., HTTP 409)
 * and forward specific error codes without depending on {@code core} domain
 * exception subclasses.</p>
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
