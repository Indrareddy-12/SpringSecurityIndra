package com.example.SecurityProjectIndra.controller;

import com.example.SecurityProjectIndra.authService.AuthService;
import com.example.SecurityProjectIndra.dto.TokenResponseDto;
import com.example.SecurityProjectIndra.dto.UserLoginDto;
import com.example.SecurityProjectIndra.dto.UserRegisterDto;
import com.example.SecurityProjectIndra.entity.User;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<User> userRegister(@RequestBody UserRegisterDto userRegisterDto){

        return new ResponseEntity<>(authService.userRegister(userRegisterDto), HttpStatus.OK);

    }

    @GetMapping("/login")
    public ResponseEntity<TokenResponseDto> userLogin(@RequestBody UserLoginDto userLoginDto){

        return new ResponseEntity<>(authService.userLogin(userLoginDto),HttpStatus.OK);

    }

    @GetMapping("/getActiveToken")
    public ResponseEntity<String>  getActiveToken(@RequestParam String refreshedToken){

        return new ResponseEntity<>(authService.generateActiveToken(refreshedToken),HttpStatus.OK);


    }

}
