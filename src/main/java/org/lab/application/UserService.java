package org.lab.application;

import org.lab.application.dto.RegisterUserDto;
import org.lab.domain.bug.BugReport;
import org.lab.domain.project.Project;
import org.lab.domain.ticket.Ticket;
import org.lab.domain.user.User;
import org.lab.domain.user.UserId;
import org.lab.domain.bug.repository.BugRepository;
import org.lab.domain.project.repository.ProjectRepository;
import org.lab.domain.ticket.repository.TicketRepository;
import org.lab.domain.user.repository.UserRepository;

import java.util.List;

public class UserService {

    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final TicketRepository ticketRepository;
    private final BugRepository bugRepository;

    public UserService(UserRepository userRepository, ProjectRepository projectRepository, TicketRepository ticketRepository, BugRepository bugRepository) {
        this.userRepository = userRepository;
        this.projectRepository = projectRepository;
        this.ticketRepository = ticketRepository;
        this.bugRepository = bugRepository;
    }

    public User register(RegisterUserDto registerUserDto) {

        userRepository.findByEmail(registerUserDto.email())
                .ifPresent(u -> {
                    throw new IllegalStateException(
                            String.format("User with email %s already exists", u.email()));
                });

        var user = new User(
                UserId.newId(),
                registerUserDto.email(),
                registerUserDto.name()
        );

        userRepository.save(user);
        return user;
    }

    public List<Project> getUserProjects(UserId userId) {
        return projectRepository.findAll().stream()
                .filter(project -> project.hasMember(userId))
                .toList();
    }

    public List<Ticket> getAssignedTickets(UserId userId) {
        return ticketRepository.findAll().stream()
                .filter(ticket -> ticket.isAssignedTo(userId))
                .toList();
    }

    public List<BugReport> getUserBugs(UserId userId) {
        return bugRepository.findAll().stream()
                .filter(bug -> bug.isAssignedTo(userId))
                .toList();
    }
}
