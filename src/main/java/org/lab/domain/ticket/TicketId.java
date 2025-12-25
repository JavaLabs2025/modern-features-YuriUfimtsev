package org.lab.domain.ticket;

import java.util.UUID;

public record TicketId(UUID value) {

    public TicketId {
        if (value == null) {
            throw new IllegalArgumentException("TicketId cannot be null");
        }
    }

    public static TicketId newId() {
        return new TicketId(UUID.randomUUID());
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
