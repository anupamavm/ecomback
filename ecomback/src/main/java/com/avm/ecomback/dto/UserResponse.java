package com.avm.ecomback.dto;

import lombok.Setter;

@Setter
public class UserResponse {

    private Long id;
    private String name;
    private String email;

    // constructor
    public UserResponse(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
}