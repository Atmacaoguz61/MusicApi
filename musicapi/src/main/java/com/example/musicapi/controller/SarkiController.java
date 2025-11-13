package com.example.musicapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.musicapi.entity.Sarki;
import com.example.musicapi.service.SarkiService;

@RestController
@RequestMapping("/api/sarki")
public class SarkiController {

    @Autowired
    private SarkiService sarkiService;

    @GetMapping("/all")
    public List<Sarki> getAllSarki() {
        return sarkiService.getAllSarki();
    }

    @PostMapping("/create")
    public Sarki createSarki(@RequestBody Sarki sarki) {
        return sarkiService.createSarki(sarki);
    }
}
