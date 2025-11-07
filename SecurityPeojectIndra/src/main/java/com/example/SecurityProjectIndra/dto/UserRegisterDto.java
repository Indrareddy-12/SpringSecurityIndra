package com.example.SecurityProjectIndra.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Set;

@Data
@AllArgsConstructor

@NoArgsConstructor
public class UserRegisterDto {
    private String userName;
    private String password;
    private Set<String> roles;

}
