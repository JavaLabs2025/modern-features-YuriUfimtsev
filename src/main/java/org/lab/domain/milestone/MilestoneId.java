package org.lab.domain.milestone;

import java.util.UUID;

public record MilestoneId(UUID value) {

    public MilestoneId {
        if (value == null) {
            throw new IllegalArgumentException("MilestoneId cannot be null");
        }
    }

    public static MilestoneId newId() {
        return new MilestoneId(UUID.randomUUID());
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
