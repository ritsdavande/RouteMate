package com.routemate.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "ride_stops",
        uniqueConstraints = {
            @UniqueConstraint(name = "uk_ride_stop_sequence", columnNames = {"ride_id", "stop_sequence"})
        },
        indexes = {
            @Index(name = "idx_ride_stops_ride_id", columnList = "ride_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RideStop extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ride_id", nullable = false)
    private Rider ride;

    @Column(name = "location", nullable = false, length = 150)
    private String location;

    @Column(name = "latitude", nullable = false)
    private Double latitude;

    @Column(name = "longitude", nullable = false)
    private Double longitude;

    @Column(name = "stop_sequence", nullable = false)
    private Integer stopSequence;

    @Column(name = "distance_from_source", nullable = false, precision = 8, scale = 2)
    private BigDecimal distanceFromSource;
}