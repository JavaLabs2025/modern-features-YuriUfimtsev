package org.lab.application;

import org.lab.domain.project.Project;
import org.lab.domain.project.ProjectId;
import org.lab.domain.project.actions.AddDeveloper;
import org.lab.domain.project.actions.AddTester;
import org.lab.domain.project.actions.AssignTeamLead;
import org.lab.domain.project.actions.ChangeMilestoneStatus;
import org.lab.domain.project.actions.CreateMilestone;
import org.lab.domain.project.actions.ProjectAction;
import org.lab.domain.user.UserId;
import org.lab.domain.user.UserRole;
import org.lab.domain.project.policy.ProjectPolicy;
import org.lab.domain.project.repository.ProjectRepository;

public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public Project createProject(
            String name,
            UserId managerId
    ) {
        Project project = new Project(
                ProjectId.newId(),
                name,
                managerId
        );

        projectRepository.save(project);
        return project;
    }

    public void execute(ProjectAction action, UserRole role) {

        if (!ProjectPolicy.isAllowed(action, role)) {
            throw new IllegalArgumentException("Operation not allowed for " + role);
        }

        switch (action) {
            case AssignTeamLead a ->
                    a.project().addMember(a.teamLeadId(), UserRole.TEAM_LEAD);

            case AddDeveloper a ->
                    a.project().addMember(a.developerId(), UserRole.DEVELOPER);

            case AddTester a ->
                    a.project().addMember(a.testerId(), UserRole.TESTER);

            case CreateMilestone c ->
                    c.project().createMilestone(c.period());

            case ChangeMilestoneStatus c ->
                    c.project().changeMilestoneStatus(c.newStatus());
        }
    }
}
