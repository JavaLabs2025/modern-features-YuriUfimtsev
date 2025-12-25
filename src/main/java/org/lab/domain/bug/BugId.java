package org.lab.domain.bug;

import java.util.UUID;

public record BugId(UUID value) {

    public BugId {
        if (value == null) {
            throw new IllegalArgumentException("BugId cannot be null");
        }
    }

    public static BugId newId() {
        return new BugId(UUID.randomUUID());
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
