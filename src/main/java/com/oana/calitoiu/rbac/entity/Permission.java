package com.oana.calitoiu.rbac.entity;

import jakarta.persistence.*;

/**
 * Permission entity – represents an atomic permission in the RBAC model.
 * Permissions define specific actions that can be assigned to roles.
 */
@Entity
@Table(name = "permissions") // Maps this entity to the "permissions" table in the database
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Unique permission code (e.g., USER_READ, REPORT_EXPORT).
     * Used by the application to identify permissions.
     */
    @Column(nullable = false, unique = true)
    private String code;

    /**
     * Human-readable description of the permission.
     */
    @Column(nullable = false)
    private String description;

    // JPA requires a no-argument constructor
    protected Permission() {
    }

    public Permission(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
