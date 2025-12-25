package org.lab.domain.project.actions;

import org.lab.domain.project.Project;
import org.lab.domain.user.UserId;

public record AddTester(
        Project project,
        UserId testerId
) implements ProjectAction {
}

