package com.example.SecurityProjectIndra.util;

import com.example.SecurityProjectIndra.entity.User;
import com.example.SecurityProjectIndra.exception.UsernameNotFoundException;
import com.example.SecurityProjectIndra.repository.RoleRepository;
import com.example.SecurityProjectIndra.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;


    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {

        User user=userRepository.findByUserName(userName).orElseThrow(()->
                new UsernameNotFoundException("User Not Found"));

        Set<SimpleGrantedAuthority> authorities=user.getRoles().
                stream().map(role->new SimpleGrantedAuthority(role.getRole())).collect(Collectors.toSet());

        return new org.springframework.security.core.userdetails.User(user.getUserName(),user.getPassword(),authorities);



    }
}
