package com.festival.tap.core.ports.exception;

import java.util.Objects;

/**
 * Base exception for the festival tap boundary contract.
 *
 * <p>Carries a {@link PortErrorCategory} and an optional error code so external
 * adapters (such as REST) can map responses without depending on {@code core}
 * domain exception subclasses.</p>
 */
public class FestivalException extends RuntimeException {

    private final PortErrorCategory category;
    private final String errorCode;

    public FestivalException(String message) {
        this(message, PortErrorCategory.INTERNAL_ERROR, null, null);
    }

    public FestivalException(String message, Throwable cause) {
        this(message, PortErrorCategory.INTERNAL_ERROR, null, cause);
    }

    public FestivalException(String message, PortErrorCategory category, String errorCode) {
        this(message, category, errorCode, null);
    }

    public FestivalException(String message, PortErrorCategory category, String errorCode, Throwable cause) {
        super(message, cause);
        this.category = Objects.requireNonNull(category, "category must not be null");
        this.errorCode = errorCode;
    }

    public PortErrorCategory category() {
        return category;
    }

    public String errorCode() {
        return errorCode;
    }
}