package com.example.SecurityProjectIndra.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class TokenResponseDto {

    private String activeToken;
    private String refreshToken;

}
