package org.lab.domain.ticket.actions;

import org.lab.domain.milestone.Milestone;
import org.lab.domain.ticket.Ticket;

public record CreateTicket(
        Milestone milestone,
        Ticket ticket
) implements TicketAction {
}
