package com.oana.calitoiu.rbac.repository;

import com.oana.calitoiu.rbac.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Permission entity.
 * Provides basic CRUD operations and permission-specific queries.
 * Permission is the managed entity, and Long represents the type of its primary key.
 */
@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {

    /**
     * Checks whether a permission with the given code already exists.
     * Useful for validating permission uniqueness before creation.
     */
    boolean existsByCode(String code);
}
