package com.festival.tap.core.ports.exception;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BoundaryExceptionsTest {

    @Test
    void festivalExceptionDefaultsAndFallbackCodesBehaveAsExpected() {
        FestivalException base = new FestivalException("boom");
        assertThat(base.category()).isEqualTo(PortErrorCategory.INTERNAL_ERROR);
        assertThat(base.errorCode()).isEqualTo("INTERNAL_ERROR");

        FestivalException blankCode = new FestivalException("boom", PortErrorCategory.CONFLICT, "   ");
        assertThat(blankCode.category()).isEqualTo(PortErrorCategory.CONFLICT);
        assertThat(blankCode.errorCode()).isEqualTo("CONFLICT");

        FestivalException explicit = new FestivalException("corrupt", PortErrorCategory.INTERNAL_ERROR, "CORRUPTED_EVENT_STREAM");
        assertThat(explicit.errorCode()).isEqualTo("CORRUPTED_EVENT_STREAM");
    }

    @Test
    void specificBoundaryExceptionsSetExpectedCategoryAndDefaultOrCustomCodes() {
        InvalidTapCommandException invalidDefault = new InvalidTapCommandException("bad command");
        assertThat(invalidDefault.category()).isEqualTo(PortErrorCategory.INVALID_INPUT);
        assertThat(invalidDefault.errorCode()).isEqualTo("INVALID_TAP_COMMAND");

        InvalidTapCommandException invalidCustom = new InvalidTapCommandException("bad", "CUSTOM_INVALID");
        assertThat(invalidCustom.errorCode()).isEqualTo("CUSTOM_INVALID");

        TapNotFoundException notFound = new TapNotFoundException("missing tap");
        assertThat(notFound.category()).isEqualTo(PortErrorCategory.NOT_FOUND);
        assertThat(notFound.errorCode()).isEqualTo("TAP_NOT_FOUND");

        TapConflictException conflictDefault = new TapConflictException("conflict");
        assertThat(conflictDefault.category()).isEqualTo(PortErrorCategory.CONFLICT);
        assertThat(conflictDefault.errorCode()).isEqualTo("TAP_CONFLICT");

        TapConflictException conflictCustom = new TapConflictException("already open", "TAP_ALREADY_OPEN");
        assertThat(conflictCustom.category()).isEqualTo(PortErrorCategory.CONFLICT);
        assertThat(conflictCustom.errorCode()).isEqualTo("TAP_ALREADY_OPEN");
    }
}
