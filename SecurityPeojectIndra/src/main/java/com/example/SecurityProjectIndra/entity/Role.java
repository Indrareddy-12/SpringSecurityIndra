package com.example.SecurityProjectIndra.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "Role_Tab")
@Entity
public class Role {

    @Id
    @SequenceGenerator(name = "roleSeq",sequenceName = "ii",initialValue = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "roleSeq")
    private int  roleId;

    private String role;
}
