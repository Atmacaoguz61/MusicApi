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
@Table(name = "sarkilar")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Sarki {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    public String ad;

    @Column(name = "album_id")
    public Integer albumId;

    @Column(name = "sanatci_id")
    public Integer sanatciId;
}
