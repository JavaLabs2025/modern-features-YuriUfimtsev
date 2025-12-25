package org.lab.domain.project.policy;

import org.lab.domain.project.actions.AddDeveloper;
import org.lab.domain.project.actions.AddTester;
import org.lab.domain.project.actions.AssignTeamLead;
import org.lab.domain.project.actions.ChangeMilestoneStatus;
import org.lab.domain.project.actions.CreateMilestone;
import org.lab.domain.project.actions.ProjectAction;
import org.lab.domain.user.UserRole;

public final class ProjectPolicy {

    public static boolean isAllowed(ProjectAction action, UserRole role) {
        return switch (action) {
            case AssignTeamLead _, AddDeveloper _, AddTester _,
                 CreateMilestone _, ChangeMilestoneStatus _ ->
                    role == UserRole.MANAGER;
        };
    }
}
