package com.album.mundial;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EstampaRepository extends JpaRepository<Estampa, Long> {
    List<Estampa> findByEquipo(String equipo);
}