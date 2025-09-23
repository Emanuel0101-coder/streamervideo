package com.emanuel.streaming.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "AVALIACAO")
public class Avaliacao {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "perfil_id", nullable = false, foreignKey = @ForeignKey(name = "fk_avaliacao_perfil"))
    private Perfil perfil;

    @ManyToOne(optional = false)
    @JoinColumn(name = "video_id", nullable = false, foreignKey = @ForeignKey(name = "fk_avaliacao_video"))
    private Video video;

    @Column(nullable = false)
    private Integer nota;

    @Column(columnDefinition = "text")
    private String comentario;

    public Integer getId() { 
      return id; 
    }
    public void setId(Integer id) { 
      this.id = id; 
    }
    public Perfil getPerfil() { 
      return perfil; 
    }
    public void setPerfil(Perfil perfil) { 
      this.perfil = perfil; 
    }
    public Video getVideo() { 
      return video;
     }
    public void setVideo(Video video) { 
      this.video = video;
     }
    public Integer getNota() { 
      return nota;
     }
    public void setNota(Integer nota) { 
      this.nota = nota;
     }
    public String getComentario() { 
      return comentario;
     }
    public void setComentario(String comentario) { 
      this.comentario = comentario;
     }
}
