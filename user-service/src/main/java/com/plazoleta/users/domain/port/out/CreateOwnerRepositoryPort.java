
package com.plazoleta.users.domain.port.out;

import com.plazoleta.users.domain.model.User;

public interface CreateOwnerRepositoryPort {

    User save(User user);

    boolean existsByEmail(String email);

    boolean existsByIdentityDocument(String identityDocument);
}
