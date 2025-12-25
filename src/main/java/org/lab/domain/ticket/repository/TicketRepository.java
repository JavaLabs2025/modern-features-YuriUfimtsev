package org.lab.domain.ticket.repository;

import org.lab.domain.BaseRepository;
import org.lab.domain.ticket.Ticket;
import org.lab.domain.ticket.TicketId;

public interface TicketRepository
        extends BaseRepository<TicketId, Ticket> {
}
