package com.resturent.savorDelights.entity;

import com.resturent.savorDelights.Enum.OrderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;


@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    @ManyToOne
    @JoinColumn(name = "userId", nullable = false)
    private User user;

//    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true,mappedBy = "order")
//    private List<cartItems> cartItems;


    private LocalDate orderDate;
    private LocalTime orderTime;
    private double total;

    @ManyToOne
    @JoinColumn(name = "reservationId", referencedColumnName = "reservationId", nullable = true)
    private Reservation reservation;




    @ManyToOne
    @JoinColumn(name = "itemId")
    private Items items;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;
}
