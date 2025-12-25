package org.lab.persistence;

import org.lab.domain.bug.BugReport;
import org.lab.domain.bug.BugId;
import org.lab.domain.bug.repository.BugRepository;

public class InMemoryBugRepository
        extends InMemoryRepository<BugId, BugReport>
        implements BugRepository {

    @Override
    protected BugId getId(BugReport bugReport) {
        return bugReport.getId();
    }
}
