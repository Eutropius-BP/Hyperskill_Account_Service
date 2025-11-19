package account.infra.persistence.repository;

import account.infra.persistence.entity.user.UserPO;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserJpaRepository extends CrudRepository<UserPO, Long> {

    Optional<UserPO> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);
}
