package com.routemate.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

import com.routemate.enums.RideStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "rides",
        indexes = {
            @Index(name = "idx_rides_rider_id", columnList = "rider_id"),
            @Index(name = "idx_rides_vehicle_id", columnList = "vehicle_id"),
            @Index(name = "idx_rides_date_status", columnList = "journey_date, status")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Rider extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "rider_id", nullable = false)
    private User rider;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @Column(name = "source", nullable = false, length = 150)
    private String source;

    @Column(name = "destination", nullable = false, length = 150)
    private String destination;

    @Column(name = "source_latitude", nullable = false)
    private Double sourceLatitude;

    @Column(name = "source_longitude", nullable = false)
    private Double sourceLongitude;

    @Column(name = "destination_latitude", nullable = false)
    private Double destinationLatitude;

    @Column(name = "destination_longitude", nullable = false)
    private Double destinationLongitude;

    @Column(name = "journey_date", nullable = false)
    private LocalDate journeyDate;

    @Column(name = "departure_time", nullable = false)
    private LocalTime departureTime;

    @Column(name = "available_seats", nullable = false)
    private Integer availableSeats;

    @Column(name = "total_expense", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalExpense;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private RideStatus status;
}