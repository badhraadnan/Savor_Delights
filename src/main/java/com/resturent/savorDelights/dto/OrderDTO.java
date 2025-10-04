package com.resturent.savorDelights.dto;

import com.resturent.savorDelights.Enum.Area;
import com.resturent.savorDelights.Enum.OrderStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDTO {
    private Long orderId;

    private Long userId;
    private String email;

    private Long tableId;
    private String tableNumber;
    private Area area;

//    private List<CartItemDisplayDTO> items;
    private String imageUrl;
    private String itemName;
    private Double price;
    private Double total;

    private LocalDate orderDate;
    private LocalTime orderTime;

    private OrderStatus orderStatus;
}
