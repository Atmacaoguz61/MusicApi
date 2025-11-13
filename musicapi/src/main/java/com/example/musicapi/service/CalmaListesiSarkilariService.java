package com.example.musicapi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.musicapi.entity.CalmaListesiSarkilari;
import com.example.musicapi.repository.CalmaListesiSarkilariRepository;

@Service
public class CalmaListesiSarkilariService {

    @Autowired
    private CalmaListesiSarkilariRepository calmaListesiSarkilariRepository;

    public List<CalmaListesiSarkilari> getAllCalmaListesiSarki() {
        return calmaListesiSarkilariRepository.findAll();
    }

    public CalmaListesiSarkilari createCalmaListesiSarki(CalmaListesiSarkilari calmaListesiSarkilari) {
        return calmaListesiSarkilariRepository.save(calmaListesiSarkilari);
    }
}
