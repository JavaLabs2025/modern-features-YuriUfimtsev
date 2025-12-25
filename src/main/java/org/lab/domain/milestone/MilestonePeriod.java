package org.lab.domain.milestone;

import java.time.LocalDate;

public record MilestonePeriod(
        LocalDate start,
        LocalDate end
) {
    public MilestonePeriod {
        if (end.isBefore(start)) {
            throw new IllegalArgumentException("Incorrect data period");
        }
    }
}
