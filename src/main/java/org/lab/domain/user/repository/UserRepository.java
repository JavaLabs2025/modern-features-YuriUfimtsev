package org.lab.domain.user.repository;

import org.lab.domain.BaseRepository;
import org.lab.domain.user.User;
import org.lab.domain.user.UserId;

import java.util.Optional;

public interface UserRepository
        extends BaseRepository<UserId, User> {

    Optional<User> findByEmail(String email);
}
