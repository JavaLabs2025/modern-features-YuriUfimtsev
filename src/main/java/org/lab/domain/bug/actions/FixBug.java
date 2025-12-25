package org.lab.domain.bug.actions;

import org.lab.domain.bug.BugReport;

public record FixBug(
        BugReport bug
) implements BugAction  {
}
