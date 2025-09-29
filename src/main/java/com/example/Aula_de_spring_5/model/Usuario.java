package com.example.Aula_de_spring_5.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@NoArgsConstructor // Construtor VAZIO
@AllArgsConstructor // Construtor COM TODOS OS ATRIBUTOS
@Data // Getters e Setters
@Entity
@Table(name = "TAB_usuarios")
public class Usuario {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false,unique = true)
    private String email;

    @Column(nullable = false)
    private String senha;

}
