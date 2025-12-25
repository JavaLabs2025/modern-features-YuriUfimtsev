package org.lab.application;

import org.lab.domain.bug.actions.BugAction;
import org.lab.domain.bug.actions.CreateBug;
import org.lab.domain.bug.actions.FixBug;
import org.lab.domain.bug.actions.VerifyBugFix;
import org.lab.domain.user.UserRole;
import org.lab.domain.bug.policy.BugPolicy;
import org.lab.domain.bug.repository.BugRepository;

public class BugService {

    private final BugRepository bugRepository;

    public BugService(BugRepository bugRepository) {
        this.bugRepository = bugRepository;
    }

    public void execute(BugAction action, UserRole role) {
        if (!BugPolicy.isAllowed(action, role)) {
            throw new IllegalArgumentException();
        }

        switch (action) {
            case CreateBug c -> bugRepository.save(c.bug());
            case FixBug f -> f.bug().fix();
            case VerifyBugFix v -> v.bug().markVerified();
        }
    }
}
