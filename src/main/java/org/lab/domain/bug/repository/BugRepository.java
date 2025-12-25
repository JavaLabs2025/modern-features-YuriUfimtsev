package org.lab.domain.bug.repository;

import org.lab.domain.BaseRepository;
import org.lab.domain.bug.BugId;
import org.lab.domain.bug.BugReport;

public interface BugRepository
        extends BaseRepository<BugId, BugReport> {
}

