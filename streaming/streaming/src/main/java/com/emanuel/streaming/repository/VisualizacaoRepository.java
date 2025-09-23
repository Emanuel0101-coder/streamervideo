package com.emanuel.streaming.repository;

import com.emanuel.streaming.entity.Visualizacao;
import com.emanuel.streaming.entity.Video;
import com.emanuel.streaming.entity.Perfil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface VisualizacaoRepository extends JpaRepository<Visualizacao, Integer> {

    // Top 10 vídeos mais assistidos
    @Query("SELECT v.video FROM Visualizacao v GROUP BY v.video ORDER BY COUNT(v) DESC")
    List<Video> findTop10MostViewedVideos(Pageable pageable);

    // Usuário que mais assistiu vídeos
    @Query("SELECT v.perfil FROM Visualizacao v GROUP BY v.perfil ORDER BY COUNT(v) DESC")
    List<Perfil> findTopUsersByViews(Pageable pageable);
}