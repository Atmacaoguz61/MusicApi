package com.example.musicapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.musicapi.entity.CalmaListesi;
import com.example.musicapi.service.CalmaListesiService;

@RestController
@RequestMapping("/api/calma-listesi")
public class CalmaListesiController {

    @Autowired
    private CalmaListesiService calmaListesiService;

    @GetMapping("/all")
    public List<CalmaListesi> getAllCalmaListesi() {
        return calmaListesiService.getAllCalmaListesi();
    }

    @PostMapping("/create")
    public CalmaListesi createCalmaListesi(@RequestBody CalmaListesi listesi) {
        return calmaListesiService.createCalmaListesi(listesi);
    }

    @PostMapping("/createCalmaListesi/{adet}/{ad}")
    public int CreateCalmaListesi2(@PathVariable int adet, @PathVariable String ad) {
        return calmaListesiService.calmaListesiOlustur(adet, ad);
    }

    @PostMapping("/yenile/{calmaListesiId}/{yeniSarkiAdet}")
public int yenileCalmaListesi(@PathVariable int calmaListesiId,@PathVariable int yeniSarkiAdet) {

    return calmaListesiService.CalmaListesiYenile(calmaListesiId, yeniSarkiAdet);
}

}
