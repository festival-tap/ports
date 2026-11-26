package com.festival.tap.core.ports.in;

import com.festival.tap.core.ports.dto.TapUsageReportDto;
import com.festival.tap.core.ports.exception.FestivalException;
import com.festival.tap.core.ports.exception.InvalidTapCommandException;
import com.festival.tap.core.ports.exception.TapNotFoundException;
import com.festival.tap.core.ports.in.command.FetchUsageReportCommand;
import com.festival.tap.core.ports.out.PricingPort;
import com.festival.tap.core.ports.out.TapEventFetchingPort;
import com.festival.tap.core.ports.out.TapRegistryPort;

/**
 * Inbound (driving) port for materializing a read-only usage and spending report for a tap
 * by replaying its immutable event stream.
 *
 * <p><strong>Contract Role ({@code ports} vs. {@code api-contract}):</strong>
 * Exposes analytical pour session data across the Java application boundary. Driving adapters
 * map incoming request parameters from {@code festival-tap/api-contract} (OpenAPI/Swagger)
 * into {@link FetchUsageReportCommand} and serialize the resulting {@link TapUsageReportDto}
 * according to the wire contract.</p>
 *
 * @see FetchUsageReportCommand
 * @see TapUsageReportDto
 * @see TapEventFetchingPort
 * @see TapRegistryPort
 * @see PricingPort
 * @see InvalidTapCommandException
 * @see TapNotFoundException
 * @see FestivalException
 */
public interface TapUsageReportFetchingUseCase {

    /**
     * Reconstructs the tap timeline from its event stream and returns a usage report.
     *
     * <p>If the event stream ends with an open pour session, the report includes that
     * session with {@code closedAt = null}.</p>
     *
     * @param command command containing the unique identifier of the target tap; never {@code null}
     * @return a calculated {@link TapUsageReportDto}; never {@code null}
     * @throws InvalidTapCommandException if the command is {@code null}
     * @throws TapNotFoundException       if the tap ID does not exist in the registry
     * @throws FestivalException          with {@code errorCode = "CORRUPTED_EVENT_STREAM"}
     *                                    if the event stream contains invalid transitions
     */
    TapUsageReportDto fetchReportFor(FetchUsageReportCommand command);
}
