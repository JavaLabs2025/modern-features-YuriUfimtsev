package org.lab.domain.ticket.policy;

import org.lab.domain.ticket.actions.AssignTicket;
import org.lab.domain.ticket.actions.CompleteTicket;
import org.lab.domain.ticket.actions.CreateTicket;
import org.lab.domain.ticket.actions.TicketAction;
import org.lab.domain.user.UserRole;

public final class TicketPolicy {

    public static boolean isAllowed(TicketAction action, UserRole role) {
        return switch (action) {
            case CreateTicket _, AssignTicket _ ->
                role == UserRole.MANAGER || role == UserRole.TEAM_LEAD;

            case CompleteTicket _ ->
                    role == UserRole.DEVELOPER || role == UserRole.TEAM_LEAD;
        };
    }
}
