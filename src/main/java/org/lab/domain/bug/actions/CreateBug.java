package org.lab.domain.bug.actions;

import org.lab.domain.bug.BugReport;
import org.lab.domain.project.Project;

public record CreateBug(
        Project project,
        BugReport bug
) implements BugAction  {
}
