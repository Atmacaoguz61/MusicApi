package com.example.musicapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.musicapi.dto.SanatciIstatistikDto;
import com.example.musicapi.entity.Sanatci;
import com.example.musicapi.service.SanatciService;

@RestController
@RequestMapping("/api/sanatci")
public class SanatciController {

    @Autowired
    private SanatciService sanatciService;

    @GetMapping("/all")
    public List<Sanatci> getAllSarkici() {
        return sanatciService.getAllSarkici();
    }

    @PostMapping("/create")
    public Sanatci createSarkici(@RequestBody Sanatci sanatci) {
        return sanatciService.createSarkici(sanatci);
    }

    @PostMapping("/createSanatci/{id}")
    public int sanatciEkle(@PathVariable int id) {
        return sanatciService.sanatciEkle(id);
    }

    @GetMapping("/istatistik")
    public List<SanatciIstatistikDto> getIstatistik() {
        return sanatciService.SanatciBazliIstatistikAl();
    }

}
