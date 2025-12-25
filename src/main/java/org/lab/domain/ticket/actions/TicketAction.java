package org.lab.domain.ticket.actions;

public sealed interface TicketAction
        permits CreateTicket, AssignTicket, CompleteTicket {
}
