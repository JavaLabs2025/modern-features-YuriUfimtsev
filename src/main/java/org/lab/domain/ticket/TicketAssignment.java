package org.lab.domain.ticket;

import org.lab.domain.milestone.MilestoneId;
import org.lab.domain.user.UserId;

import java.util.List;

public record TicketAssignment(
        MilestoneId milestoneId,
        List<UserId> developersId
) { }
