package com.oana.calitoiu.rbac.entity;

import jakarta.persistence.*;

import java.util.List;

/**
 * Role entity – core RBAC concept.
 * A role groups multiple permissions and can be assigned to many users
 * Each user is assigned exactly one role in this project design.
 */
@Entity
@Table(name = "roles") // Maps this entity to the "roles" table in the database
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // Generates a UUID as primary key
    private String id;

    /**
     * Unique role name (e.g., ADMIN, MANAGER, USER).
     * Used to identify the role in the system.
     */
    @Column(nullable = false, unique = true)
    private String name;

    /**
     * Role -> Permissions:
     * Many-to-many relationship because:
     * - One role can include multiple permissions
     * - The same permission can be reused across multiple roles
     * Permissions are fetched lazily and loaded only when accessed.
     */
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "role_permissions", // Name of the join table that links roles and permissions
            joinColumns = @JoinColumn(name = "role_id"), // Foreign key column referencing the Role entity (roles.id)
            inverseJoinColumns = @JoinColumn(name = "permission_id"), // Foreign key column referencing the Permission entity (permissions.id)
            uniqueConstraints = @UniqueConstraint(columnNames = {"role_id", "permission_id"}) // Ensures that the same role–permission combination cannot be inserted twice
    )
    private List<Permission> permissions;

    /**
     * Role -> Users:
     * One role can be assigned to many users.
     * This is the inverse side of the User Role relationship (mappedBy = "role").
     * Users are fetched lazily and loaded only when accessed.
     */
    @OneToMany(mappedBy = "role", fetch = FetchType.LAZY)
    private List<User> users;

    // JPA requires a no-argument constructor to instantiate entities via reflection when loading data from the database.
    protected Role() {
    }

    public Role(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Permission> getPermissions() {
        return permissions;
    }

    public void setPermissions(List<Permission> permissions) {
        this.permissions = permissions;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }
}
