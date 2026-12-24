package com.chargical.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "stations")
public class Stations {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "station_id")
    private int stationId;
    @Column(nullable = false)
    private String stationName;
    @Column(nullable = false)
    private String location;
    @Enumerated(EnumType.STRING)
    private Chargertype chargerType;
    @Column(nullable = false)
    private Double pricePerUnit;
    @Enumerated(EnumType.STRING)
    private Status stationStatus;
}
