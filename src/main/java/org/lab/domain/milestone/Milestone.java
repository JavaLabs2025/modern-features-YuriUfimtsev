package org.lab.domain.milestone;

import org.lab.domain.ticket.Ticket;

import java.util.ArrayList;
import java.util.List;

public class Milestone {

    private final MilestoneId id;
    private final MilestonePeriod period;

    private MilestoneStatus status = MilestoneStatus.OPENED;
    private final List<Ticket> tickets = new ArrayList<>();

    public Milestone(MilestoneId id, MilestonePeriod period) {
        this.id = id;
        this.period = period;
    }

    public MilestoneId getId() {
        return id;
    }

    public MilestoneStatus getStatus() {
        return status;
    }

    public void activate() {
        if (status != MilestoneStatus.OPENED) {
            throw new IllegalStateException("Only Opened milestone can be activated");
        }

        status = MilestoneStatus.ACTIVE;
    }

    public void addTicket(Ticket ticket) {
        if (status == MilestoneStatus.CLOSED) {
            throw new IllegalStateException("Cannot add ticket to Closed milestone");
        }

        tickets.add(ticket);
    }

    public void close() {
        if (status != MilestoneStatus.ACTIVE) {
            throw new IllegalStateException("Only Active milestone can be closed");
        }

        if (tickets.stream().anyMatch(t -> !t.isDone())) {
            throw new IllegalStateException("Not all the tickets have been completed");
        }

        status = MilestoneStatus.CLOSED;
    }

    @Override
    public String toString() {
        return "Milestone{id=%s, period=%s, status=%s, tickets=%d}"
                .formatted(id, period, status, tickets.size());
    }
}
