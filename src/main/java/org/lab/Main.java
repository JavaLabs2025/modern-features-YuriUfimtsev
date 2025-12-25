import org.lab.application.BugService;
import org.lab.application.ProjectService;
import org.lab.application.TicketService;
import org.lab.application.UserService;
import org.lab.application.dto.RegisterUserDto;

import org.lab.domain.bug.BugAssignment;
import org.lab.domain.bug.BugId;
import org.lab.domain.bug.BugReport;
import org.lab.domain.bug.actions.CreateBug;
import org.lab.domain.bug.actions.FixBug;
import org.lab.domain.bug.actions.VerifyBugFix;

import org.lab.domain.milestone.MilestonePeriod;
import org.lab.domain.milestone.MilestoneStatus;

import org.lab.domain.project.Project;
import org.lab.domain.project.actions.AddDeveloper;
import org.lab.domain.project.actions.AddTester;
import org.lab.domain.project.actions.ChangeMilestoneStatus;
import org.lab.domain.project.actions.CreateMilestone;

import org.lab.domain.ticket.Ticket;
import org.lab.domain.ticket.TicketAssignment;
import org.lab.domain.ticket.TicketId;
import org.lab.domain.ticket.actions.AssignTicket;
import org.lab.domain.ticket.actions.CompleteTicket;
import org.lab.domain.ticket.actions.CreateTicket;

import org.lab.domain.user.User;
import org.lab.domain.user.UserRole;

import org.lab.persistence.InMemoryBugRepository;
import org.lab.persistence.InMemoryProjectRepository;
import org.lab.persistence.InMemoryTicketRepository;
import org.lab.persistence.InMemoryUserRepository;

import java.time.LocalDate;
import java.util.List;

void main(String[] args) {
    runDemo();
}

void runDemo() {
    var userRepository = new InMemoryUserRepository();
    var projectRepository = new InMemoryProjectRepository();
    var ticketRepository = new InMemoryTicketRepository();
    var bugRepository = new InMemoryBugRepository();

    var userService = new UserService(
            userRepository,
            projectRepository,
            ticketRepository,
            bugRepository
    );

    var projectService = new ProjectService(projectRepository);
    var ticketService = new TicketService(ticketRepository);
    var bugService = new BugService(bugRepository);

    User manager = userService.register(
            new RegisterUserDto("manager@mail.com", "Ivan")
    );

    User developer = userService.register(
            new RegisterUserDto("dev@mail.com", "Arseniy")
    );

    User tester = userService.register(
            new RegisterUserDto("tester@mail.com", "Anton")
    );

    Project project = projectService.createProject(
            "Modern java project",
            manager.id()
    );

    projectService.execute(
            new AddDeveloper(project, developer.id()),
            UserRole.MANAGER
    );

    projectService.execute(
            new AddTester(project, tester.id()),
            UserRole.MANAGER
    );

    MilestonePeriod period = new MilestonePeriod(
            LocalDate.now(),
            LocalDate.now().plusDays(14)
    );

    projectService.execute(
            new CreateMilestone(project, period),
            UserRole.MANAGER
    );

    Ticket ticket = new Ticket(
            TicketId.newId(),
            "Implement feature X"
    );

    var milestone = project.getActiveMilestone()
            .orElseThrow();

    ticketService.execute(
            new CreateTicket(milestone, ticket),
            UserRole.MANAGER
    );

    ticketService.execute(
            new AssignTicket(
                    ticket,
                    new TicketAssignment(milestone.getId(), List.of(developer.id()))
            ),
            UserRole.MANAGER
    );

    ticketService.execute(
            new CompleteTicket(ticket),
            UserRole.DEVELOPER
    );

    BugReport bug = new BugReport(
            BugId.newId(),
            "The most important bug"
    );

    bug.assign(
            new BugAssignment(developer.id())
    );

    bugService.execute(
            new CreateBug(project, bug),
            UserRole.TESTER
    );

    bugService.execute(
            new FixBug(bug),
            UserRole.DEVELOPER
    );

    bugService.execute(
            new VerifyBugFix(bug),
            UserRole.TESTER
    );

    projectService.execute(
            new ChangeMilestoneStatus(project, MilestoneStatus.CLOSED),
            UserRole.MANAGER
    );

    IO.println("\nUsers");
    userRepository.findAll().forEach(IO::println);

    IO.println("\nProjects");
    userService.getUserProjects(developer.id())
            .forEach(p -> {
                IO.println(p);

                p.getActiveMilestone()
                        .ifPresent(m -> {
                            IO.println("  Active milestone:");
                            IO.println("    " + m);
                        });
            });


    IO.println("\nTickets");
    userService.getAssignedTickets(developer.id())
            .forEach(t -> {
                IO.println("  " + t);
            });

    IO.println("\nBugs");
    userService.getUserBugs(developer.id())
            .forEach(b -> {
                IO.println("  " + b);
            });
}
