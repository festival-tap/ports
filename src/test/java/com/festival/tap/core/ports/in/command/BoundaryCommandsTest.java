package com.festival.tap.core.ports.in.command;

import com.festival.tap.core.ports.exception.InvalidTapCommandException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BoundaryCommandsTest {

    @Test
    void createTapCommandRejectsNullAndNonPositiveOrNonFiniteFlowVolume() {
        assertThatThrownBy(() -> new CreateTapCommand(null))
                .isInstanceOf(InvalidTapCommandException.class);
        assertThatThrownBy(() -> new CreateTapCommand(0.0))
                .isInstanceOf(InvalidTapCommandException.class);
        assertThatThrownBy(() -> new CreateTapCommand(-1.5))
                .isInstanceOf(InvalidTapCommandException.class);
        assertThatThrownBy(() -> new CreateTapCommand(Double.NaN))
                .isInstanceOf(InvalidTapCommandException.class);
        assertThatThrownBy(() -> new CreateTapCommand(Double.POSITIVE_INFINITY))
                .isInstanceOf(InvalidTapCommandException.class);

        CreateTapCommand cmd = new CreateTapCommand(0.75);
        assertThat(cmd.flowVolume()).isEqualTo(0.75);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   "})
    void fetchUsageReportCommandRejectsBlankTapId(String blankId) {
        assertThatThrownBy(() -> new FetchUsageReportCommand(blankId))
                .isInstanceOf(InvalidTapCommandException.class);
    }

    @Test
    void fetchUsageReportCommandRejectsNullAndAcceptsValidTapId() {
        assertThatThrownBy(() -> new FetchUsageReportCommand(null))
                .isInstanceOf(InvalidTapCommandException.class);

        FetchUsageReportCommand cmd = new FetchUsageReportCommand("tap-1");
        assertThat(cmd.tapId()).isEqualTo("tap-1");
    }

    @Test
    void tapEventCommandEnforcesRequiredFields() {
        Instant now = Instant.parse("2026-11-27T00:00:00Z");

        assertThatThrownBy(() -> new TapEventCommand(null, "tap-1", "open", now))
                .isInstanceOf(InvalidTapCommandException.class);
        assertThatThrownBy(() -> new TapEventCommand("evt-1", "  ", "open", now))
                .isInstanceOf(InvalidTapCommandException.class);
        assertThatThrownBy(() -> new TapEventCommand("evt-1", "tap-1", "", now))
                .isInstanceOf(InvalidTapCommandException.class);
        assertThatThrownBy(() -> new TapEventCommand("evt-1", "tap-1", "open", null))
                .isInstanceOf(InvalidTapCommandException.class);

        TapEventCommand cmd = new TapEventCommand("evt-1", "tap-1", "open", now);
        assertThat(cmd.eventId()).isEqualTo("evt-1");
        assertThat(cmd.tapId()).isEqualTo("tap-1");
        assertThat(cmd.status()).isEqualTo("open");
        assertThat(cmd.occurredAt()).isEqualTo(now);
    }
}
