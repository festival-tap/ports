package com.festival.tap.core.ports.in.command;

import com.festival.tap.core.ports.dto.TapUsageReportDto;
import com.festival.tap.core.ports.exception.InvalidTapCommandException;
import com.festival.tap.core.ports.exception.TapNotFoundException;
import com.festival.tap.core.ports.in.TapUsageReportFetchingUseCase;

/**
 * Immutable application-boundary command carrying the tap identifier for which to fetch
 * a usage and spending report.
 *
 * <p><strong>Contract Role ({@code ports} vs. {@code api-contract}):</strong>
 * Inbound driving adapters translate external route/query parameters specified in
 * {@code festival-tap/api-contract} (OpenAPI/Swagger) into this Java command before
 * invoking {@link TapUsageReportFetchingUseCase}. Structural presence is validated at
 * construction time, while tap existence is verified by the use case.</p>
 *
 * @param tapId unique identifier of the target tap (non-null, non-blank)
 * @see TapUsageReportFetchingUseCase
 * @see TapUsageReportDto
 * @see InvalidTapCommandException
 * @see TapNotFoundException
 */
public record FetchUsageReportCommand(String tapId) {

    /**
     * Compact constructor enforcing structural validation.
     *
     * @throws InvalidTapCommandException if {@code tapId} is {@code null} or blank
     */
    public FetchUsageReportCommand {
        if (tapId == null || tapId.isBlank()) {
            throw new InvalidTapCommandException("tapId must not be null or blank");
        }
    }
}
