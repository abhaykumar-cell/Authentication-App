package com.abhay.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoleDto {

    private UUID id;

    @NotBlank(message = "Role name is required")
    @Size(min = 3, max = 30, message = "Role name must be between 3 and 30 characters")
    private String name;
}
