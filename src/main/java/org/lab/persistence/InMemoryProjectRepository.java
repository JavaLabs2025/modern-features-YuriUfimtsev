package org.lab.persistence;

import org.lab.domain.project.Project;
import org.lab.domain.project.ProjectId;
import org.lab.domain.project.repository.ProjectRepository;

public class InMemoryProjectRepository
        extends InMemoryRepository<ProjectId, Project>
        implements ProjectRepository {

    @Override
    protected ProjectId getId(Project project) {
        return project.getId();
    }
}

