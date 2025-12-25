package org.lab.domain.ticket.actions;

import org.lab.domain.ticket.Ticket;

public record CompleteTicket(
        Ticket ticket
) implements TicketAction {
}
