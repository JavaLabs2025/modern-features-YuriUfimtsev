package org.lab.domain.project.actions;

import org.lab.domain.project.Project;
import org.lab.domain.milestone.MilestoneStatus;

public record ChangeMilestoneStatus(
        Project project,
        MilestoneStatus newStatus
) implements ProjectAction {
}
