package com.oana.calitoiu.rbac.entity;

import jakarta.persistence.*;

/**
 * User entity – represents an application user.
 * Each user is assigned exactly one role.
 * Permissions are derived from the assigned role.
 */
@Entity
@Table(name = "users") // Maps this entity to the "users" table in the database
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    /**
     * Unique username used for authentication(e.g., oana, ionut).
     */
    @Column(nullable = false, unique = true)
    private String username;

    /**
     * User -> Role relationship:
     * Many users can share the same role.
     * Each user has exactly one role.
     * The associated role is loaded lazily and fetched only when accessed.
     * JoinColumn defines the foreign key column in the "users" table.
     * The column "role_id" stores the reference to the primary key of the "roles" table.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    // JPA requires a no-argument constructor
    protected User() {
    }

    public User(String username, Role role) {
        this.username = username;
        this.role = role;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
