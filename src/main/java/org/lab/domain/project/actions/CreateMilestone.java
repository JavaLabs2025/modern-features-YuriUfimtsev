package org.lab.domain.project.actions;

import org.lab.domain.milestone.MilestonePeriod;
import org.lab.domain.project.Project;

public record CreateMilestone(
        Project project,
        MilestonePeriod period
) implements ProjectAction {
}
