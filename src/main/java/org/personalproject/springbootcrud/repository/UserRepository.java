package org.personalproject.springbootcrud.repository;

import org.personalproject.springbootcrud.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Spring Data JPA provides built-in methods:
    // - save()
    // - findById()
    // - findAll()
    // - deleteById()
    // - existsById()
    // etc.

    // You can add custom queries:
    Optional<User> findByEmail(String email);
    List<User> findByAgeGreaterThan(Integer age);

    @Query("SELECT u FROM User u WHERE u.email LIKE %:email%")
    Page<User> searchUsersByEmail(@Param("email") String email, Pageable pageable);
}
