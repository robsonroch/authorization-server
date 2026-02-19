package br.com.robson.authorization_server.adapters.out.persistence;

import java.util.Optional;
import java.util.UUID;

import br.com.robson.authorization_server.adapters.out.persistence.mapper.UserMapper;
import br.com.robson.authorization_server.adapters.out.persistence.repository.UserJpaRepository;
import br.com.robson.authorization_server.domain.model.User;
import br.com.robson.authorization_server.domain.port.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * Adapter de persistência para usuários (fase 3).
 */
@Repository
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepositoryPort {

    private final UserJpaRepository userJpaRepository;
    private final UserMapper userMapper;

    @Override
    public Optional<User> findById(UUID id) {
        return userJpaRepository.findById(id).map(userMapper::toDomain);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userJpaRepository.findByUsername(username).map(userMapper::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userJpaRepository.findByEmail(email).map(userMapper::toDomain);
    }

    @Override
    public User save(User user) {
        if (user.getId() != null) {
            return userJpaRepository.findById(user.getId())
                    .map(existing -> {
                        existing.setUsername(user.getUsername());
                        existing.setEmail(user.getEmail());
                        existing.setFullName(user.getFullName());
                        existing.setPasswordHash(user.getPasswordHash());
                        existing.setEnabled(user.isEnabled());
                        return userMapper.toDomain(userJpaRepository.save(existing));
                    })
                    .orElseGet(() -> userMapper.toDomain(userJpaRepository.save(userMapper.toEntity(user))));
        }

        return userMapper.toDomain(userJpaRepository.save(userMapper.toEntity(user)));
    }
}
