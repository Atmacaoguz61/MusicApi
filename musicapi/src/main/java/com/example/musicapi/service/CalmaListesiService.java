package com.example.musicapi.service;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.musicapi.entity.CalmaListesi;
import com.example.musicapi.entity.CalmaListesiSarkilari;
import com.example.musicapi.entity.Sarki;
import com.example.musicapi.repository.CalmaListesiRepository;
import com.example.musicapi.repository.CalmaListesiSarkilariRepository;
import com.example.musicapi.repository.SarkiRepository;

@Service
public class CalmaListesiService {

    @Autowired
    private CalmaListesiRepository calmaListesiRepository;
    @Autowired
    private SarkiService sarkiService;
    @Autowired
    private CalmaListesiSarkilariRepository calmaListesiSarkilariRepository;
    @Autowired
    private SarkiRepository sarkiRepository;

    public List<CalmaListesi> getAllCalmaListesi() {
        return calmaListesiRepository.findAll();
    }

    public CalmaListesi createCalmaListesi(CalmaListesi calmaListesi) {
        return calmaListesiRepository.save(calmaListesi);
    }

    @Transactional
    public int calmaListesiOlustur(int adet, String ad) {

        if (adet <= 0 || ad == null || ad.trim().isEmpty()) {
            throw new RuntimeException("Hatalı giriş yaptınız.");
        }

        // Veritabanındaki kullanılmamış şarkıları çek
        List<Sarki> unusedSongs = sarkiRepository.findUnusedSongs();

        if (adet > unusedSongs.size()) {
            throw new RuntimeException("İstenen şarkı adedi kullanılabilir şarkı sayısından fazladır.");
        }

        CalmaListesi liste = new CalmaListesi();
        liste.setAd(ad);
        liste = calmaListesiRepository.save(liste);

        Random random = new Random();

        for (int i = 0; i < adet; i++) {

            int index = random.nextInt(unusedSongs.size());
            Sarki rastgele = unusedSongs.get(index);

            CalmaListesiSarkilari kayit = new CalmaListesiSarkilari();
            kayit.setCalmaListesiId(liste.getId());
            kayit.setSarkiId(rastgele.getId());

            calmaListesiSarkilariRepository.save(kayit);

            unusedSongs.remove(index);
        }

        return liste.getId();
    }

    @Transactional
    public int CalmaListesiYenile(int calmaListesiId, int yeniSarkiAdet) {

        CalmaListesi liste = calmaListesiRepository.findById(calmaListesiId)
                .orElseThrow(() -> new RuntimeException("Çalma listesi bulunamadı"));

        calmaListesiSarkilariRepository.deleteByCalmaListesiId(calmaListesiId);

        List<Sarki> unused = sarkiRepository.findUnusedSongs();

        if (yeniSarkiAdet > unused.size()) {
            throw new RuntimeException("İstenen şarkı adedi kullanılabilir şarkı sayısından fazladır.");
        }

        Random random = new Random();

        for (int i = 0; i < yeniSarkiAdet; i++) {

            int index = random.nextInt(unused.size());
            Sarki rastgele = unused.get(index);

            CalmaListesiSarkilari cls = new CalmaListesiSarkilari();
            cls.setCalmaListesiId(calmaListesiId);
            cls.setSarkiId(rastgele.getId());

            calmaListesiSarkilariRepository.save(cls);

            unused.remove(index);
        }

        return calmaListesiId;
    }

}
