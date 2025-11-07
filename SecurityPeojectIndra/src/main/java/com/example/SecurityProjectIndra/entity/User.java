package com.example.SecurityProjectIndra.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "user_Tab")
public class User {

    @Id
    @SequenceGenerator(name = "seq01",sequenceName = "oo",initialValue = 1,allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "seq01")
    private int userId;

    @Column(unique = true)
    private String userName;

    private String password;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "role_usersTable",
                joinColumns = @JoinColumn(name = "userId"),
                 inverseJoinColumns = @JoinColumn(name = "roleId")

    )
    private Set<Role> roles=new HashSet<Role>();
}
