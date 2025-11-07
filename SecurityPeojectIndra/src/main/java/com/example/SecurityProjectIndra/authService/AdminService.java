package com.example.SecurityProjectIndra.authService;

import com.example.SecurityProjectIndra.entity.User;
import com.example.SecurityProjectIndra.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class AdminService {
    private final UserRepository userRepository;

    public List<User> getAllUsers(){
        return userRepository.findAll();

    }
}
