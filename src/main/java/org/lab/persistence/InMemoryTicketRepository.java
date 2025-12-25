package org.lab.persistence;

import org.lab.domain.ticket.Ticket;
import org.lab.domain.ticket.TicketId;
import org.lab.domain.ticket.repository.TicketRepository;

public class InMemoryTicketRepository
        extends InMemoryRepository<TicketId, Ticket>
        implements TicketRepository {

    @Override
    protected TicketId getId(Ticket ticket) {
        return ticket.getId();
    }
}

