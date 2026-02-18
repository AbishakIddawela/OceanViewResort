package com.oceanview.model;

import java.util.Objects;

/**
 * User – System User model (Staff / Admin)
 *
 * ARCHITECTURE: Model Layer – represents an authenticated system user.
 * SECURITY NOTE: The password field stores only hashed values (SHA-256).
 *                Plain-text passwords are NEVER stored or logged.
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public class User {

    // =====================================================================
    // Fields – private (Encapsulation)
    // =====================================================================
    private int    id;
    private String username;
    private String passwordHash;     // SHA-256 hash only
    private String role;             // ADMIN | STAFF
    private String fullName;
    private boolean active;

    // =====================================================================
    // Constructors
    // =====================================================================
    public User() {}

    public User(String username, String passwordHash, String role, String fullName) {
        this.username     = username;
        this.passwordHash = passwordHash;
        this.role         = role;
        this.fullName     = fullName;
        this.active       = true;
    }

    // =====================================================================
    // Getters & Setters
    // =====================================================================
    public int getId()                    { return id; }
    public void setId(int id)             { this.id = id; }

    public String getUsername()           { return username; }
    public void setUsername(String u)     { this.username = u; }

    public String getPasswordHash()       { return passwordHash; }
    public void setPasswordHash(String p) { this.passwordHash = p; }

    public String getRole()               { return role; }
    public void setRole(String r)         { this.role = r; }

    public String getFullName()           { return fullName; }
    public void setFullName(String fn)    { this.fullName = fn; }

    public boolean isActive()             { return active; }
    public void setActive(boolean a)      { this.active = a; }

    public boolean isAdmin()              { return "ADMIN".equalsIgnoreCase(role); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return Objects.equals(username, user.username);
    }

    @Override
    public int hashCode() { return Objects.hash(username); }

    @Override
    public String toString() {
        return "User{id=" + id + ", username='" + username + "', role='" + role + "'}";
    }
}
