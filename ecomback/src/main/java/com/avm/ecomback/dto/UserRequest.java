package com.avm.ecomback.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter

public class UserRequest {

    @NotBlank
    private String name;

    @Email
    private String email;

    // getters & setters
}