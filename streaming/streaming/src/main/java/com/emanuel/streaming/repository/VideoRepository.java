package com.emanuel.streaming.repository;

import com.emanuel.streaming.entity.Video;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VideoRepository extends JpaRepository<Video, Integer> {
    List<Video> findByTituloContainingIgnoreCaseOrderByTituloAsc(String titulo);
    List<Video> findByCategoria_NomeIgnoreCaseOrderByTituloAsc(String categoria);
}