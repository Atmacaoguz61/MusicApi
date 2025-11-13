package com.example.musicapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.musicapi.entity.CalmaListesiSarkilari;
import com.example.musicapi.service.CalmaListesiSarkilariService;

@RestController
@RequestMapping("/api/calma-listesi-sarki")
public class CalmaListesiSarkilariController {

    @Autowired
    private CalmaListesiSarkilariService clsService;

    @GetMapping("/all")
    public List<CalmaListesiSarkilari> getAllCalmaListesiSarki() {
        return clsService.getAllCalmaListesiSarki();
    }

    @PostMapping("/create")
    public CalmaListesiSarkilari createCalmaListesiSarki(@RequestBody CalmaListesiSarkilari cls) {
        return clsService.createCalmaListesiSarki(cls);
    }
}
