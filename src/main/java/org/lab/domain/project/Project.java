package org.lab.domain.project;

import org.lab.domain.bug.BugReport;
import org.lab.domain.milestone.Milestone;
import org.lab.domain.milestone.MilestoneId;
import org.lab.domain.milestone.MilestonePeriod;
import org.lab.domain.milestone.MilestoneStatus;
import org.lab.domain.user.UserRole;
import org.lab.domain.user.UserId;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Project {

    private final ProjectId id;
    private final String name;

    private final Map<UserId, UserRole> members = new HashMap<>();
    private final List<Milestone> milestones = new ArrayList<>();
    private final List<BugReport> bugReports = new ArrayList<>();

    private Milestone activeMilestone;

    public Project(ProjectId id, String name) {
        this.id = id;
        this.name = name;
    }

    public Project(ProjectId id, String name, UserId managerId) {
        this.id = id;
        this.name = name;
        members.put(managerId, UserRole.MANAGER);
    }

    public ProjectId getId() {
        return id;
    }

    public void addMember(UserId userId, UserRole role) {
        members.put(userId, role);
    }

    public boolean hasMember(UserId userId) {
        return members.containsKey(userId);
    }

    public boolean hasManager() {
        return members.values().stream()
                .anyMatch(role -> role.equals(UserRole.MANAGER));
    }

    public UserRole roleOf(UserId userId) {
        return members.get(userId);
    }

    public Milestone createMilestone(MilestonePeriod period) {

        if (activeMilestone != null) {
            throw new IllegalStateException("Project already has active milestone");
        }

        Milestone milestone = new Milestone(
                MilestoneId.newId(),
                period
        );

        milestones.add(milestone);
        activeMilestone = milestone;
        milestone.activate();

        return milestone;
    }

    public Optional<Milestone> getActiveMilestone() {
        return Optional.ofNullable(activeMilestone);
    }

    public void changeMilestoneStatus(MilestoneStatus newStatus) {
        if (activeMilestone == null) {
            throw new IllegalStateException("No active milestone");
        }

        switch (newStatus) {
            case ACTIVE -> throw new IllegalStateException("Milestone already active");
            case CLOSED -> {
                activeMilestone.close();
                activeMilestone = null;
            }
            case OPENED ->
                    throw new IllegalArgumentException("Cannot revert milestone to Opened");
        }
    }

    public void reportBug(BugReport bugReport) {
        bugReports.add(bugReport);
    }

    @Override
    public String toString() {
        return "Project{id=%s, name='%s'} members=%s activeMilestone=%s "
                .formatted(id, name, members, activeMilestone);
    }
}
