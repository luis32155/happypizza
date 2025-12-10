package com.pizza.authusersms.domain.repository;

import com.pizza.authusersms.domain.model.User;
import java.util.List;
import java.util.Optional;

public interface UserRepository {
    Optional<User> findByEmail(String email);
    User save(User user);
    List<User> findAll();
}
