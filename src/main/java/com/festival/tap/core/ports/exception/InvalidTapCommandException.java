package com.festival.tap.core.ports.exception;

public class InvalidTapCommandException extends FestivalException {

    public static final String DEFAULT_ERROR_CODE = "INVALID_TAP_COMMAND";

    public InvalidTapCommandException(String message) {
        super(message, PortErrorCategory.INVALID_INPUT, DEFAULT_ERROR_CODE);
    }

    public InvalidTapCommandException(String message, Throwable cause) {
        super(message, PortErrorCategory.INVALID_INPUT, DEFAULT_ERROR_CODE, cause);
    }
}
