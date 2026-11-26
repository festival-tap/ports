package com.festival.tap.core.ports.exception;

/**
 * Boundary exception thrown when an inbound command or domain input fails validation.
 *
 * <p><strong>Contract Role ({@code ports} vs. {@code api-contract}):</strong>
 * Exposed on the {@code ports} boundary with {@link PortErrorCategory#INVALID_INPUT}
 * (default {@code errorCode = "INVALID_TAP_COMMAND"}) so driving adapters implementing
 * {@code festival-tap/api-contract} can map structural or domain input rejections
 * (e.g., HTTP {@code 400 Bad Request}) without coupling to {@code festival-tap/core}
 * validation subtypes.</p>
 *
 * @see FestivalException
 * @see PortErrorCategory#INVALID_INPUT
 */
public class InvalidTapCommandException extends FestivalException {

    public static final String DEFAULT_ERROR_CODE = "INVALID_TAP_COMMAND";

    public InvalidTapCommandException(String message) {
        this(message, DEFAULT_ERROR_CODE, null);
    }

    public InvalidTapCommandException(String message, String errorCode) {
        this(message, errorCode, null);
    }

    public InvalidTapCommandException(String message, Throwable cause) {
        this(message, DEFAULT_ERROR_CODE, cause);
    }

    public InvalidTapCommandException(String message, String errorCode, Throwable cause) {
        super(
                message,
                PortErrorCategory.INVALID_INPUT,
                (errorCode == null || errorCode.isBlank()) ? DEFAULT_ERROR_CODE : errorCode,
                cause
        );
    }
}
