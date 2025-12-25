package org.lab.domain.bug.actions;

import org.lab.domain.bug.BugReport;

public record VerifyBugFix(
        BugReport bug
) implements BugAction  {
}
