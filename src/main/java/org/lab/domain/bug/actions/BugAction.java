package org.lab.domain.bug.actions;

public sealed interface BugAction
        permits CreateBug, FixBug, VerifyBugFix {
}
