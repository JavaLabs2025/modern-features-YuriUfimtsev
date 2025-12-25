package org.lab.domain.ticket;

import org.lab.domain.user.UserId;

public class Ticket {

    private final TicketId id;
    private final String description;
    private TicketStatus status = TicketStatus.NEW;
    private TicketAssignment assignment;

    public Ticket(TicketId id, String description) {
        this.id = id;
        this.description = description;
    }

    public TicketId getId() {
        return id;
    }

    public void assign(TicketAssignment assignment) {
        this.assignment = assignment;
    }

    public boolean isAssignedTo(UserId userId) {
        return assignment.developersId().contains(userId);
    }

    public void start() {
        this.status = TicketStatus.IN_PROGRESS;
    }

    public void complete() {
        this.status = TicketStatus.DONE;
    }

    public boolean isDone() {
        return status == TicketStatus.DONE;
    }

    @Override
    public String toString() {
        return "Ticket{id=%s, title='%s', status=%s, assignees=%s}"
                .formatted(id, description, status, assignment.developersId());
    }
}
