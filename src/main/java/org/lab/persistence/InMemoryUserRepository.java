package org.lab.persistence;

import org.lab.domain.user.User;
import org.lab.domain.user.UserId;
import org.lab.domain.user.repository.UserRepository;

import java.util.Optional;

public class InMemoryUserRepository
        extends InMemoryRepository<UserId, User>
        implements UserRepository {

    @Override
    protected UserId getId(User user) {
        return user.id();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return storage.values().stream()
                .filter(user -> user.name().equals(email))
                .findFirst();
    }
}

