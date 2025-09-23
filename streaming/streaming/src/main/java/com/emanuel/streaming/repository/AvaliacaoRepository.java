package com.emanuel.streaming.repository;

import com.emanuel.streaming.entity.Avaliacao;
import com.emanuel.streaming.entity.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface AvaliacaoRepository extends JpaRepository<Avaliacao, Integer> {

    @Query("SELECT a.video FROM Avaliacao a GROUP BY a.video ORDER BY AVG(a.nota) DESC")
    List<Video> findTop10VideosByAverageRating(Pageable pageable);
}
