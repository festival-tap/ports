package com.festival.tap.core.ports.exception;

/**
 * Transport-neutral error categories exposed across the {@code ports} boundary.
 */
public enum PortErrorCategory {
    INVALID_INPUT,
    NOT_FOUND,
    CONFLICT,
    INTERNAL_ERROR
}
