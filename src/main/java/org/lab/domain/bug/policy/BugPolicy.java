package org.lab.domain.bug.policy;

import org.lab.domain.bug.actions.BugAction;
import org.lab.domain.bug.actions.CreateBug;
import org.lab.domain.bug.actions.FixBug;
import org.lab.domain.bug.actions.VerifyBugFix;
import org.lab.domain.user.UserRole;

public final class BugPolicy {

    public static boolean isAllowed(BugAction action, UserRole role) {
        return switch (action) {
            case CreateBug _ ->
                    role == UserRole.DEVELOPER || role == UserRole.TESTER;

            case FixBug _ ->
                    role == UserRole.DEVELOPER;

            case VerifyBugFix _ ->
                    role == UserRole.TESTER;
        };
    }
}
