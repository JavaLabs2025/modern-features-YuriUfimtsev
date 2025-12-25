package org.lab.application;

import org.lab.domain.ticket.actions.AssignTicket;
import org.lab.domain.ticket.actions.TicketAction;
import org.lab.domain.ticket.policy.TicketPolicy;
import org.lab.domain.ticket.actions.CompleteTicket;
import org.lab.domain.ticket.actions.CreateTicket;
import org.lab.domain.ticket.repository.TicketRepository;
import org.lab.domain.user.UserRole;

public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public void execute(TicketAction action, UserRole role) {

        if (!TicketPolicy.isAllowed(action, role)) {
            throw new IllegalArgumentException(
                    "Operation not allowed for role " + role
            );
        }

        switch (action) {
            case CreateTicket ct -> {
                    ticketRepository.save(ct.ticket());
                    ct.milestone().addTicket(ct.ticket());
            }

            case AssignTicket at ->
                    at.ticket().assign(at.assignment());

            case CompleteTicket ct ->
                    ct.ticket().complete();
        }
    }
}
