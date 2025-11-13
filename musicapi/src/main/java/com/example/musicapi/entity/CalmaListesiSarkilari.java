package com.example.musicapi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "calma_listeleri_sarkilari")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CalmaListesiSarkilari {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "calma_listesi_id")
    private Integer calmaListesiId;

    @Column(name = "sarki_id")
    private Integer sarkiId;
}
