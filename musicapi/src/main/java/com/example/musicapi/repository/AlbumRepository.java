package com.example.musicapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.musicapi.entity.Album;

@Repository
public interface AlbumRepository extends JpaRepository<Album, Integer> {
    List<Album> findBySanatciId(Integer sanatciId);

}
