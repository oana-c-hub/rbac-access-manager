package com.oana.calitoiu.rbac.repository;

import com.oana.calitoiu.rbac.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for User entity.
 * Provides basic CRUD operations and user-specific queries.
 * User is the managed entity, and String represents the type of its primary key.
 */
@Repository
public interface UserRepository extends JpaRepository<User, String> {

    /**
     * Retrieves a user by its unique username.
     */
    User findByUsername(String username);

    /**
     * Checks whether a user with the given username already exists.
     * Useful for validating username uniqueness before creation.
     */
    boolean existsByUsername(String username);
}

