package org.lab.domain.project.actions;

import org.lab.domain.project.Project;
import org.lab.domain.user.UserId;

public record AddDeveloper(
        Project project,
        UserId developerId
) implements ProjectAction {
}

