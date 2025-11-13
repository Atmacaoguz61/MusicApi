package com.example.musicapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.musicapi.entity.Sarki;

@Repository
public interface SarkiRepository extends JpaRepository<Sarki, Integer> {
    int countByAlbumId(Integer albumId);

    @Query("""
                SELECT s FROM Sarki s
                WHERE s.id NOT IN (
                    SELECT cls.sarkiId FROM CalmaListesiSarkilari cls
                )
            """)
    List<Sarki> findUnusedSongs();

}
