package com.festival.tap.core.ports.exception;

public class TapNotFoundException extends FestivalException {

    public static final String DEFAULT_ERROR_CODE = "TAP_NOT_FOUND";

    public TapNotFoundException(String message) {
        super(message, PortErrorCategory.NOT_FOUND, DEFAULT_ERROR_CODE);
    }

    public TapNotFoundException(String message, Throwable cause) {
        super(message, PortErrorCategory.NOT_FOUND, DEFAULT_ERROR_CODE, cause);
    }
}
