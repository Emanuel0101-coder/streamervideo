    package com.emanuel.streaming.entity;

    import jakarta.persistence.*;
    import java.util.ArrayList;
    import java.util.List;

    @Entity
    @Table(name = "PERFIL", uniqueConstraints = {
            @UniqueConstraint(name = "uk_perfil_nome", columnNames = "nome_perfil")
    })
    public class Perfil {

        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;

        @Column(name = "nome_perfil", nullable = false, length = 255)
        private String nomePerfil;

        @ManyToOne(optional = false)
        @JoinColumn(name = "usuario_id", nullable = false, foreignKey = @ForeignKey(name = "fk_perfil_usuario"))
        private Usuario usuario;

        @OneToMany(mappedBy = "perfil", cascade = CascadeType.ALL, orphanRemoval = true)
        private List<Visualizacao> visualizacoes = new ArrayList<>();

        @OneToMany(mappedBy = "perfil", cascade = CascadeType.ALL, orphanRemoval = true)
        private List<Avaliacao> avaliacoes = new ArrayList<>();

        public Integer getId() { 
            return id; 
        }
        public void setId(Integer id) { 
            this.id = id;
         }
        public String getNomePerfil() { 
            return nomePerfil;
         }
        public void setNomePerfil(String nomePerfil) { 
            this.nomePerfil = nomePerfil;
         }
        public Usuario getUsuario() { 
            return usuario; 
        }
        public void setUsuario(Usuario usuario) { 
            this.usuario = usuario;
         }
        public List<Visualizacao> getVisualizacoes() { 
            return visualizacoes;
         }
        public void setVisualizacoes(List<Visualizacao> visualizacoes) { 
            this.visualizacoes = visualizacoes;
         }
        public List<Avaliacao> getAvaliacoes() { 
            return avaliacoes;
         }
        public void setAvaliacoes(List<Avaliacao> avaliacoes) { 
            this.avaliacoes = avaliacoes;
         }
    }