package com.example.dms.persistence.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(
        name = "users",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_users_username", columnNames = "userName"),
                @UniqueConstraint(name = "uk_users_email", columnNames = "email")
        }
)
public class UserEntity extends BaseEntity{

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "username", nullable = false, length = 100)
    private String username;

    @Column(name = "email", nullable = false, length = 255)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "s3_prefix", nullable = false, length = 255)
    private String s3Prefix;

    protected UserEntity() {
    }

    public UserEntity(UUID id, String username, String email, String passwordHash, String s3Prefix) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.s3Prefix = s3Prefix;
        onCreate();
    }

    @PreUpdate
    protected void preUpdate() {
        onUpdate();
    }

    public UUID getId() {
        return id;
    }

}
