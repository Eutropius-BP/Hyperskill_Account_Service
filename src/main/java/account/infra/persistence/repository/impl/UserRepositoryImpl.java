package account.infra.persistence.repository.impl;

import account.domain.model.user.User;
import account.domain.repository.UserRepository;
import account.infra.persistence.entity.user.UserPO;
import account.infra.mapper.UserDOPOMapper;
import account.infra.persistence.repository.UserJpaRepository;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public class UserRepositoryImpl implements UserRepository {

    @Resource
    private UserJpaRepository userJpaRepository;

    @Override
    public Optional<User> findByEmailIgnoreCase(String email) {
        return userJpaRepository.findByEmailIgnoreCase(email)
                .map(UserDOPOMapper::toDomain);
    }

    @Override
    public boolean existsByEmailIgnoreCase(String email) {
        return userJpaRepository.existsByEmailIgnoreCase(email);
    }

    @Override
    @Transactional
    public User save(User user) {
        UserPO saved = userJpaRepository.save(UserDOPOMapper.toPO(user));
        return UserDOPOMapper.toDomain(saved);
    }
}