package br.com.robson.authorization_server.domain.port;

import java.util.Optional;
import java.util.UUID;

import br.com.robson.authorization_server.domain.model.User;

/**
 * Porta de repositório de usuário.
 */
public interface UserRepositoryPort {

	Optional<User> findById(UUID id);

	Optional<User> findByUsername(String username);

	Optional<User> findByEmail(String email);

	User save(User user);
}
