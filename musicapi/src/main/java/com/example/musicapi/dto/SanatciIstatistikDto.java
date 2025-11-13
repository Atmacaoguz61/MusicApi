package com.example.musicapi.dto;

import lombok.AllArgsConstructor;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class SanatciIstatistikDto {
    public String sanatciAd;
    public int toplamAlbum;
    public int toplamSarki;
}
