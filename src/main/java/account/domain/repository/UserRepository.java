package account.domain.repository;

import account.domain.model.user.User;

import java.util.Optional;

public interface UserRepository {

    Optional<User> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

    User save(User user);
}
