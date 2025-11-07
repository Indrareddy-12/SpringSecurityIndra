package com.example.SecurityProjectIndra.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Component;


@AllArgsConstructor
@Data
public class UserLoginDto {

    private String username;
    private String password;
}
