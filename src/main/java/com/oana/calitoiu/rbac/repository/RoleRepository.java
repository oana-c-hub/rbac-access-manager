package com.oana.calitoiu.rbac.repository;

import com.oana.calitoiu.rbac.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Role entity.
 * Provides basic CRUD operations and role-specific queries.
 * Role is the managed entity, and String represents the type of its primary key.
 */
@Repository
public interface RoleRepository extends JpaRepository<Role, String> {

    /**
     * Checks whether a role with the given name already exists.
     * Useful for validating role uniqueness before creation.
     */
    boolean existsByName(String name);
}
