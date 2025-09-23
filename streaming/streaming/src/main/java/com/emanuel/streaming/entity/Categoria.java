package com.emanuel.streaming.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "CATEGORIA", uniqueConstraints = {
        @UniqueConstraint(name = "uk_categoria_nome", columnNames = "nome")
})
public class Categoria {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 255)
    private String nome;

    public Integer getId() { 
        return id;
     }
    public void setId(Integer id) { 
        this.id = id;
     }
    public String getNome() { 
        return nome;
     }
    public void setNome(String nome) { 
        this.nome = nome;
     }
}