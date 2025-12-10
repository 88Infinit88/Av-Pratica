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
@Table(name = "recursos")
@EqualsAndHashCode(callSuper = false)
public class Recursos extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String nome;

    @ManyToMany(mappedBy = "recursos")
    private Set<Ambiente> ambientes = new HashSet<>();
}