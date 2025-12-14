package com.coding.projects.lovable_clone.entity;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDateTime;
@Getter
@Setter
public class User {

    private Long id;
    private String email;
    private String passwordHash;
    private String name;

    private String avatarUrl;

    Instant createdAt;

    Instant UpdatedAt;

    Instant deletedAt; //soft delete
}
