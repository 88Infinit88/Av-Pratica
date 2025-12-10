package com.example.demo.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ambiente")
@EqualsAndHashCode(callSuper = false)
public class Ambiente extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String nome;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false)
    private String localizacao;

    @Column(nullable = false)
    private int capacidade = 1;

    @ManyToMany
    @JoinTable(
            name = "ambiente_recursos",
            joinColumns = @JoinColumn(name = "ambiente_id"),
            inverseJoinColumns = @JoinColumn(name = "recurso_id")
    )
    private Set<Recursos> recursos = new HashSet<>();
}