package com.emanuel.streaming.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "USUARIO", uniqueConstraints = {
        @UniqueConstraint(name = "uk_usuario_email", columnNames = "email")
})
public class Usuario {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 255)
    private String nome;

    @Column(nullable = false, length = 255)
    private String email;

    @Column(nullable = false, length = 255)
    private String senha;

    @Column(nullable = false)
    private LocalDate dataCadastro = LocalDate.now();


    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Perfil> perfis = new ArrayList<>();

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
    public String getEmail() { 
        return email;
     }
    public void setEmail(String email) { 
        this.email = email;
     }
    public String getSenha() { 
        return senha;
     }
    public void setSenha(String senha) { 
        this.senha = senha;
     }
    public LocalDate getDataCadastro() { 
        return dataCadastro;
     }
    public void setDataCadastro(LocalDate dataCadastro) { 
        this.dataCadastro = dataCadastro;
     }
    public List<Perfil> getPerfis() { 
        return perfis;
     }
    public void setPerfis(List<Perfil> perfis) { 
        this.perfis = perfis;
     }
}