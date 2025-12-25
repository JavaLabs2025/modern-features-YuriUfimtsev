package org.lab.domain.project.actions;

public sealed interface ProjectAction
        permits AssignTeamLead, AddDeveloper, AddTester,
        CreateMilestone, ChangeMilestoneStatus {
}
