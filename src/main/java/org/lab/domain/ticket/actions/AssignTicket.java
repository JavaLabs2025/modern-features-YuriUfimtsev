package org.lab.domain.ticket.actions;

import org.lab.domain.ticket.Ticket;
import org.lab.domain.ticket.TicketAssignment;

public record AssignTicket(
        Ticket ticket,
        TicketAssignment assignment
) implements TicketAction {
}
