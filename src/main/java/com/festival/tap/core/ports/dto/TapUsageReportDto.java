package com.festival.tap.core.ports.dto;

import com.festival.tap.core.ports.in.TapUsageReportFetchingUseCase;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Passive boundary transfer object representing an analytical usage report for a
 * single tap asset across {@code festival-tap/ports} boundaries.
 *
 * <p><strong>Contract Role ({@code ports} vs. {@code api-contract}):</strong>
 * Carries materialized usage report data out of {@code festival-tap/core}. Driving adapters
 * map this record and its {@link PourSessionDto} elements into the external response schema
 * defined in {@code festival-tap/api-contract} (OpenAPI/Swagger).</p>
 *
 * @param reportId        unique identifier of this usage report
 * @param snapshotAt      UTC timestamp at which open pour sessions are evaluated
 * @param tapId           unique identifier of the beer tap dispenser
 * @param pourSessionList immutable list of pouring sessions associated with this tap
 * @see PourSessionDto
 * @see TapUsageReportFetchingUseCase
 */
public record TapUsageReportDto(
        UUID reportId,
        Instant snapshotAt,
        String tapId,
        List<PourSessionDto> pourSessionList
) {
    public TapUsageReportDto {
        Objects.requireNonNull(pourSessionList, "pourSessionList must not be null");
        pourSessionList = List.copyOf(pourSessionList);
    }
}
