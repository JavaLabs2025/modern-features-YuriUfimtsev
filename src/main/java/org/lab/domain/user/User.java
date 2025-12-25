package org.lab.domain.user;

public record User(
        UserId id,
        String email,
        String name
) {
}