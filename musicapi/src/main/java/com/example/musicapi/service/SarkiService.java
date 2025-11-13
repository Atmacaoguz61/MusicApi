package com.example.musicapi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.musicapi.entity.Sarki;
import com.example.musicapi.repository.SarkiRepository;

@Service
public class SarkiService {

    public long count() {
        return sarkiRepository.count();
    }

   
    @Autowired
    private SarkiRepository sarkiRepository;

    public List<Sarki> getAllSarki() {
        return sarkiRepository.findAll();
    }

    public Sarki createSarki(Sarki sarki) {
        return sarkiRepository.save(sarki);
    }
}
