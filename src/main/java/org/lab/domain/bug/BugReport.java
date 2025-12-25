package org.lab.domain.bug;

import org.lab.domain.user.UserId;

public class BugReport {

    private final BugId id;
    private final String description;
    private BugStatus status = BugStatus.NEW;
    private BugAssignment assignment;

    public BugReport(BugId id, String description) {
        this.id = id;
        this.description = description;
    }

    public BugId getId() {
        return id;
    }

    public void assign(BugAssignment assignment) {
        this.assignment = assignment;
    }

    public boolean isAssignedTo(UserId userId) {
        return assignment.developerId().equals(userId);
    }

    public void fix() {
        status = BugStatus.FIXED;
    }

    public void markVerified() {
        if (status != BugStatus.FIXED) {
            throw new IllegalStateException(
                    "Bug can be tested only after fixes"
            );
        }

        status = BugStatus.TESTED;
    }

    public void test() {
        status = BugStatus.TESTED;
    }

    public void close() {
        status = BugStatus.CLOSED;
    }

    @Override
    public String toString() {
        return "Bug{id=%s, status=%s, assignedTo=%s, description='%s'}"
                .formatted(id, status, assignment.developerId(), description);
    }
}
