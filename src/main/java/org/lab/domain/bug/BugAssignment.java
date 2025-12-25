package org.lab.domain.bug;

import org.lab.domain.user.UserId;

public record BugAssignment(
        UserId developerId
) { }
