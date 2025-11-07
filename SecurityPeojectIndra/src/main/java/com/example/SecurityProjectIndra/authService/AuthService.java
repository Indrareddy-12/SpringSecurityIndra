package com.example.SecurityProjectIndra.authService;

import com.example.SecurityProjectIndra.dto.TokenResponseDto;
import com.example.SecurityProjectIndra.dto.UserLoginDto;
import com.example.SecurityProjectIndra.dto.UserRegisterDto;
import com.example.SecurityProjectIndra.entity.User;
import com.example.SecurityProjectIndra.repository.RoleRepository;
import com.example.SecurityProjectIndra.repository.UserRepository;
import com.example.SecurityProjectIndra.util.CustomUserDetailsService;
import com.example.SecurityProjectIndra.util.JwtUtilService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.antlr.v4.runtime.Token;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;


@Service
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtilService jwtUtilService;
    private final UserDetailsService userDetailsService;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService customUserDetailsService;

    public AuthService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder, JwtUtilService jwtUtilService, UserDetailsService userDetailsService, AuthenticationManager authenticationManager, CustomUserDetailsService customUserDetailsService) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtilService = jwtUtilService;
        this.userDetailsService = userDetailsService;
        this.authenticationManager = authenticationManager;
        this.customUserDetailsService = customUserDetailsService;
    }

    public User userRegister(UserRegisterDto userRegisterDto){

        User user=new User();

        user.setUserName(userRegisterDto.getUserName());
        user.setPassword(passwordEncoder.encode(userRegisterDto.getPassword()));
        user.setRoles(
                userRegisterDto.getRoles().stream()
                        .map(role->roleRepository.findByRole(role).orElseThrow(()->new
                                UsernameNotFoundException("Role Does not valid"))).collect(Collectors.toSet()));
                userRepository.save(user);

                return user;

    }

    public TokenResponseDto userLogin(UserLoginDto userLoginDto){

        Authentication authentication= authenticationManager.authenticate(new
                UsernamePasswordAuthenticationToken(userLoginDto.getUsername(),userLoginDto.getPassword()));

        UserDetails userDetails= (UserDetails) authentication.getPrincipal();
        return new TokenResponseDto( jwtUtilService.generateToken(userDetails), jwtUtilService.generateRefreshToken(userDetails));

    }

    public String generateActiveToken(String refreshedToken){

        String userName= jwtUtilService.extractName(refreshedToken);
        UserDetails userDetails= customUserDetailsService.loadUserByUsername(userName);
        String token= jwtUtilService.generateToken(userDetails);
        return token;




    }



}
