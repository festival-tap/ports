package com.festival.tap.core.ports.dto;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TapUsageReportDtoTest {

    @Test
    void rejectsNullSessionListAndCopiesDefensively() {
        UUID reportId = UUID.randomUUID();
        Instant snapshotAt = Instant.parse("2026-11-27T00:00:00Z");

        assertThatThrownBy(() -> new TapUsageReportDto(reportId, snapshotAt, "tap-1", null))
                .isInstanceOf(NullPointerException.class);

        PourSessionDto openSession = new PourSessionDto(
                "tap-1", 0.5, Instant.parse("2026-11-26T23:50:00Z"), null, 12.25);
        List<PourSessionDto> mutable = new ArrayList<>(List.of(openSession));

        TapUsageReportDto report = new TapUsageReportDto(reportId, snapshotAt, "tap-1", mutable);
        mutable.clear();

        assertThat(report.pourSessionList()).containsExactly(openSession);
        assertThat(report.pourSessionList().getFirst().closedAt()).isNull();
        assertThatThrownBy(() -> report.pourSessionList().add(openSession))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
