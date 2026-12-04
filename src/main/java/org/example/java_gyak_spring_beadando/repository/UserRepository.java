package org.example.java_gyak_spring_beadando.repository;

import org.example.java_gyak_spring_beadando.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
