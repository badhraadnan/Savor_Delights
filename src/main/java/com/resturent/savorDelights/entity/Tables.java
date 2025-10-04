package com.resturent.savorDelights.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.resturent.savorDelights.Enum.Area;
import com.resturent.savorDelights.Enum.TableStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Tables {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tableId;

    @Column(unique = true, nullable = false)
    private String tableNumber;

    @Column(nullable = false)
    private int capacity;

    @OneToMany(mappedBy = "table")
    @JsonIgnore
    private List<Reservation> reservations;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Area area;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TableStatus status;

}
