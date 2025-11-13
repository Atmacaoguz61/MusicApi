package com.example.musicapi.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.musicapi.dto.SanatciIstatistikDto;
import com.example.musicapi.entity.Album;
import com.example.musicapi.entity.Sanatci;
import com.example.musicapi.entity.Sarki;
import com.example.musicapi.repository.AlbumRepository;
import com.example.musicapi.repository.SanatciRepository;
import com.example.musicapi.repository.SarkiRepository;

@Service
public class SanatciService {

    private String randomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }

        return sb.toString();
    }

    private int randomSarkiSayisi() {
        Random random = new Random();
        return random.nextInt(15 - 6 + 1) + 6; // 6–15 arası
    }

    private LocalDate randomDate(LocalDate start, LocalDate end) {
        long startEpochDay = start.toEpochDay();
        long endEpochDay = end.toEpochDay();

        long randomDay = startEpochDay + (long) (Math.random() * (endEpochDay - startEpochDay));

        return LocalDate.ofEpochDay(randomDay);
    }

    private LocalDate randomTarih() {
        LocalDate start = LocalDate.of(1980, 1, 1);
        LocalDate end = LocalDate.of(2024, 12, 31);

        long startEpoch = start.toEpochDay();
        long endEpoch = end.toEpochDay();

        long randomDay = startEpoch + (long) (Math.random() * (endEpoch - startEpoch));

        return LocalDate.ofEpochDay(randomDay);
    }

    @Autowired
    private SanatciRepository sanatciRepository;

    @Autowired
    private AlbumRepository albumRepository;

    @Autowired
    private SarkiRepository sarkiRepository;

    public List<Sanatci> getAllSarkici() {
        return sanatciRepository.findAll();
    }

    public Sanatci createSarkici(Sanatci sanatci) {
        return sanatciRepository.save(sanatci);
    }

    public int sanatciEkle(int adet) {
        Sanatci sanatci1 = new Sanatci();

        sanatci1.ad = randomString(5);
        sanatci1.kurulusTarihi = randomTarih();
        sanatciRepository.save(sanatci1);
        for (int i = 0; i < adet; i++) {
            Album album = new Album();

            album.sanatciId = sanatci1.id;
            album.ad = randomString(10);
            album.cikisTarihi = randomTarih();

            albumRepository.save(album);

            int sarkiAdedi = randomSarkiSayisi();
            for (int j = 0; j < sarkiAdedi; j++) {
                Sarki sarki = new Sarki();
                sarki.ad = randomString(15);
                sarki.albumId = album.sanatciId;
                sarki.sanatciId = sanatci1.id;

                sarkiRepository.save(sarki);

            }

        }
        return sanatci1.id;

    }

    public List<SanatciIstatistikDto> SanatciBazliIstatistikAl() {

        List<Sanatci> sanatcilar = sanatciRepository.findAll();
        List<SanatciIstatistikDto> sonuc = new ArrayList<>();

        for (Sanatci sanatci : sanatcilar) {

            List<Album> albumler = albumRepository.findBySanatciId(sanatci.getId());
            int albumSayisi = albumler.size();

            int toplamSarkiSayisi = 0;
            for (Album album : albumler) {
                toplamSarkiSayisi += sarkiRepository.countByAlbumId(album.getId());
            }

            sonuc.add(new SanatciIstatistikDto(
                    sanatci.getAd(),
                    albumSayisi,
                    toplamSarkiSayisi));
        }

        sonuc.sort((a, b) -> Integer.compare(b.getToplamSarki(), a.getToplamSarki()));

        return sonuc;
    }

}
