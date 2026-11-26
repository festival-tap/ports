package com.festival.tap.core.ports.dto;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Passive boundary transfer object representing an analytical usage report for a
 * single tap asset across hexagonal ports.
 *
 * @param reportId        unique identifier of this usage report
 * @param snapshotAt      UTC timestamp at which open pour sessions are evaluated
 * @param tapId           unique identifier of the beer tap dispenser
 * @param pourSessionList list of pouring sessions associated with this tap
 */
public record TapUsageReportDto(
        UUID reportId,
        Instant snapshotAt,
        String tapId,
        List<PourSessionDto> pourSessionList
) {}