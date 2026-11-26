
package com.plazoleta.users.infrastructure.output.persistence.repository;

import com.plazoleta.users.infrastructure.output.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserJpaRepository extends JpaRepository<UserEntity, Long> {

    boolean existsByEmail(String email);

    boolean existsByIdentityDocument(String identityDocument);

    Optional<UserEntity> findByEmail(String email);

}
