package com.realestate.demo.dto;

import com.realestate.demo.model.Role;
import lombok.Data;

@Data
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private Role role;
    private String phone;
}