package com.festival.tap.core.ports.dto;

/**
 * Passive boundary transfer object representing a physical beer tap dispenser
 * configuration across hexagonal ports.
 *
 * @param id         unique identifier of the dispenser
 * @param flowVolume fixed flow rate in liters per second
 */
public record TapDto(
        String id,
        double flowVolume
) {}