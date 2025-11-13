package com.example.musicapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.musicapi.entity.CalmaListesiSarkilari;

@Repository
public interface CalmaListesiSarkilariRepository extends JpaRepository<CalmaListesiSarkilari, Integer> {
    void deleteByCalmaListesiId(Integer calmaListesiId);

}
