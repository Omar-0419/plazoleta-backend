package com.plazoleta.users.infrastructure.output.persistence.adapter;

import com.plazoleta.users.domain.model.Role;
import com.plazoleta.users.domain.model.User;
import com.plazoleta.users.domain.port.out.CreateOwnerRepositoryPort;
import com.plazoleta.users.domain.port.out.FindUserByIdRepositoryPort;
import java.util.Optional;
import com.plazoleta.users.domain.port.out.FindUserByEmailRepositoryPort;
import com.plazoleta.users.infrastructure.output.persistence.entity.UserEntity;
import com.plazoleta.users.infrastructure.output.persistence.repository.UserJpaRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UserPersistenceAdapter implements
        CreateOwnerRepositoryPort,
        FindUserByIdRepositoryPort,
        FindUserByEmailRepositoryPort {

    private final UserJpaRepository userJpaRepository;

    public UserPersistenceAdapter(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public User save(User user) {
        UserEntity entity = new UserEntity();

        entity.setFirstName(user.getFirstName());
        entity.setLastName(user.getLastName());
        entity.setIdentityDocument(user.getIdentityDocument());
        entity.setPhone(user.getPhone());
        entity.setEmail(user.getEmail());
        entity.setRole(user.getRole().name());
        entity.setPassword(user.getPassword());
        entity.setRestaurantId(user.getRestaurantId());

        UserEntity saved = userJpaRepository.save(entity);

        return mapToDomain(saved);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userJpaRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByIdentityDocument(String identityDocument) {
        return userJpaRepository.existsByIdentityDocument(identityDocument);
    }

    @Override
    public Optional<User> findById(Long id) {
        return userJpaRepository.findById(id)
                .map(this::mapToDomain);
    }

    private User mapToDomain(UserEntity entity) {
        return new User(
                entity.getId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getIdentityDocument(),
                entity.getPhone(),
                entity.getEmail(),
                Role.valueOf(entity.getRole()),
                entity.getPassword(),
                entity.getRestaurantId()
        );
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userJpaRepository.findByEmail(email)
                .map(this::mapToDomain);
    }
}
