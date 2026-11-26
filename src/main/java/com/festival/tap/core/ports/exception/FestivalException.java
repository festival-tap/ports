package com.festival.tap.core.ports.exception;

import java.util.Objects;

/**
 * Base runtime exception for the {@code festival-tap/ports} hexagonal boundary contract.
 *
 * <p><strong>Contract Role ({@code ports} vs. {@code api-contract}):</strong>
 * Carries a transport-neutral {@link PortErrorCategory} and a guaranteed non-blank
 * {@code errorCode} so driving adapters (such as REST handlers implementing
 * {@code festival-tap/api-contract}) can map failures to HTTP status codes and populate
 * standardized error response schemas without importing {@code festival-tap/core}
 * exception subtypes.</p>
 *
 * @see PortErrorCategory
 * @see InvalidTapCommandException
 * @see TapNotFoundException
 * @see TapConflictException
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
        this.errorCode = (errorCode == null || errorCode.isBlank()) ? category.name() : errorCode;
    }

    public PortErrorCategory category() {
        return category;
    }

    public String errorCode() {
        return errorCode;
    }
}
