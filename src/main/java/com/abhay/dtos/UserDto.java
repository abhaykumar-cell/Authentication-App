package com.abhay.dtos;

import com.abhay.entity.Provider;
import com.abhay.entity.Role;
import jakarta.validation.constraints.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class UserDto {

    private UUID id;

    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
    private String name;

    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 20, message = "Password must be 6–20 characters long")
    private String pass;

    @Pattern(
            regexp = "^(http|https)://.*$",
            message = "Image must be a valid URL"
    )
    private String image;

    private boolean enable = true;

    private Instant createdAt = Instant.now();

    private Instant updateAt = Instant.now();

    @NotNull(message = "Provider is required")
    private Provider provider = Provider.LOCAL;

    @NotEmpty(message = "User must have at least one role")
    private Set<Role> roles = new HashSet<>();
}