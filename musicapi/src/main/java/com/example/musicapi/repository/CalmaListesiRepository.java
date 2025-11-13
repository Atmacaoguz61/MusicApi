package com.example.musicapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.musicapi.entity.CalmaListesi;

@Repository
public interface CalmaListesiRepository extends JpaRepository<CalmaListesi, Integer> {
}
