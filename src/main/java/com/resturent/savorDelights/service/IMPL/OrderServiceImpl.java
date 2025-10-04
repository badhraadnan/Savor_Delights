package com.resturent.savorDelights.service.IMPL;

import com.resturent.savorDelights.Enum.OrderStatus;
import com.resturent.savorDelights.Enum.ReservationStatus;
import com.resturent.savorDelights.Enum.Status;
import com.resturent.savorDelights.Enum.TableStatus;
import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.CartItemDisplayDTO;
import com.resturent.savorDelights.dto.OrderDTO;
import com.resturent.savorDelights.entity.*;
import com.resturent.savorDelights.repo.*;
import com.resturent.savorDelights.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private cartItemsRepo cartRepo;

    @Autowired
    private ReservationRepo reservationRepo;

    @Autowired
    private itemsRepo itemsRepo;

    @Autowired
    private TableRepo tableRepo;

//    @Override
//    public ResponseModel placeOrder(Long userId) {
//        // 🛒 Fetch cart items
//        List<cartItems> cartItems = cartRepo.findByUser_UserId(userId);
//
//        if (cartItems.isEmpty()) {
//            return new ResponseModel(HttpStatus.NOT_FOUND, null, "Cart is empty. Cannot place order.");
//        }
//
//        // 👤 Fetch user
//        Optional<User> userOptional = userRepository.findById(userId);
//        if (userOptional.isEmpty()) {
//            return new ResponseModel(HttpStatus.NOT_FOUND, null, "User not found.");
//        }
//
//        User user = userOptional.get();
//
//        Optional<Reservation> latestReservationOpt = reservationRepo.findTopByUser_UserIdOrderByReservationDateDescReservationTimeDesc(userId);
//        if (latestReservationOpt.isEmpty()) {
//            return new ResponseModel(HttpStatus.BAD_REQUEST, null, "No active reservation found for this user.");
//        }
//
//        List<Orders> savedOrders = new ArrayList<>();
//
//        for (cartItems ci : cartItems) {
//            Orders order = Orders.builder()
//                    .user(user)
//                    .orderDate(LocalDate.now())
//                    .orderTime(LocalTime.now())
//                    .total(ci.getPrice())
//                    .items(ci.getItems())
//                    .orderStatus(OrderStatus.PENDING)
//                    .reservation(latestReservationOpt.get())
//                    .build();
//
//            Orders savedOrder = orderRepository.save(order);
//            savedOrders.add(savedOrder);
//        }
//
//
//        List<OrderDTO> dtos = savedOrders.stream().map(order -> {
//            Reservation res = order.getReservation();
//            Tables table = res != null ? res.getTable() : null;
//
//            return OrderDTO.builder()
//                    .orderId(order.getOrderId())
//                    .userId(order.getUser().getUserId())
//                    .email(order.getUser().getEmail())
//                    .itemName(order.getItems().getName())
//                    .price(order.getItems().getPrice())
//                    .total(order.getTotal())
//                    .orderDate(order.getOrderDate())
//                    .orderTime(order.getOrderTime())
//                    .orderStatus(order.getOrderStatus())
//                    .tableId(table != null ? table.getTableId() : null)
//                    .tableNumber(table != null ? table.getTableNumber() : null)
//                    .area(table != null ? table.getArea() : null)
//                    .build();
//        }).collect(Collectors.toList());
//
//        return new ResponseModel(HttpStatus.CREATED, dtos, "Order placed successfully!");
//
//    }

//    @Override
//    public ResponseModel placeOrder(Long userId) {
//        // 🛒 Fetch cart items
//        List<cartItems> cartItems = cartRepo.findByUser_UserId(userId);
//
//        if (cartItems.isEmpty()) {
//            return new ResponseModel(HttpStatus.NOT_FOUND, null, "Cart is empty. Cannot place order.");
//        }
//
//        // 👤 Fetch user
//        Optional<User> userOptional = userRepository.findById(userId);
//        if (userOptional.isEmpty()) {
//            return new ResponseModel(HttpStatus.NOT_FOUND, null, "User not found.");
//        }
//        User user = userOptional.get();
//
//        Optional<Reservation> latestReservationOpt = reservationRepo
//                .findTopByUser_UserIdOrderByReservationDateDescReservationTimeDesc(userId);
//
//        if (latestReservationOpt.isEmpty()) {
//            return new ResponseModel(HttpStatus.BAD_REQUEST, null, "No reservation found for this user.");
//        }
//
//        Reservation reservation = latestReservationOpt.get();
//
//        if (reservation.getStatus() == ReservationStatus.CANCELLED) {
//            return new ResponseModel(HttpStatus.BAD_REQUEST, null, "Your reservation has been cancelled. Please create a new one.");
//        }
//
//        List<Orders> savedOrders = new ArrayList<>();
//
//        for (cartItems ci : cartItems) {
//            Orders order = Orders.builder()
//                    .user(user)
//                    .orderDate(LocalDate.now())
//                    .orderTime(LocalTime.now())
//                    .total(ci.getPrice())
//                    .items(ci.getItems())
//                    .orderStatus(OrderStatus.PENDING)
//                    .reservation(reservation)
//                    .build();
//
//            Orders savedOrder = orderRepository.save(order);
//            savedOrders.add(savedOrder);
//        }
//
//        // 🔄 Convert to DTOs
//        List<OrderDTO> dtos = savedOrders.stream().map(order -> {
//            Reservation res = order.getReservation();
//            Tables table = (res != null) ? res.getTable() : null;
//
//            cartRepo.deleteByUser_UserId(userId);
//
//            return OrderDTO.builder()
//                    .orderId(order.getOrderId())
//                    .userId(order.getUser().getUserId())
//                    .email(order.getUser().getEmail())
//                    .imageUrl(order.getItems().getImageUrl())
//                    .itemName(order.getItems().getName())
//                    .price(order.getItems().getPrice())
//                    .total(order.getTotal())
//                    .orderDate(order.getOrderDate())
//                    .orderTime(order.getOrderTime())
//                    .orderStatus(order.getOrderStatus())
//                    .tableId(table != null ? table.getTableId() : null)
//                    .tableNumber(table != null ? table.getTableNumber() : null)
//                    .area(table != null ? table.getArea() : null)
//                    .build();
//        }).collect(Collectors.toList());
//
//        return new ResponseModel(HttpStatus.CREATED, dtos, "Order placed successfully!");
//    }

    @Override
    public ResponseModel placeOrder(Long userId) {
        List<cartItems> cartItems = cartRepo.findByUser_UserId(userId);

        if (cartItems.isEmpty()) {
            return new ResponseModel(HttpStatus.NOT_FOUND, null, "Cart is empty. Cannot place order.");
        }

        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User Not Found"));



        Reservation reservation = reservationRepo
                .findTopByUser_UserIdOrderByReservationDateDescReservationTimeDesc(userId)
                .orElseThrow(() -> new RuntimeException("Reservation not found for user. Please reserve a table first."));

        List<Orders> savedOrders = new ArrayList<>();

        for (cartItems ci : cartItems) {
            Orders order = Orders.builder()
                    .user(user)
                    .orderDate(LocalDate.now())
                    .orderTime(LocalTime.now())
                    .total(ci.getPrice())
                    .items(ci.getItems())
                    .orderStatus(OrderStatus.PENDING)
                    .reservation(reservation)
                    .build();

            Orders savedOrder = orderRepository.save(order);
            savedOrders.add(savedOrder);
        }

        cartRepo.deleteByUser_UserId(userId);

        List<OrderDTO> dtos = savedOrders.stream().map(order -> {
            Tables table = order.getReservation().getTable();
            return OrderDTO.builder()
                    .orderId(order.getOrderId())
                    .userId(order.getUser().getUserId())
                    .email(order.getUser().getEmail())
                    .imageUrl(order.getItems().getImageUrl())
                    .itemName(order.getItems().getName())
                    .price(order.getItems().getPrice())
                    .total(order.getTotal())
                    .orderDate(order.getOrderDate())
                    .orderTime(order.getOrderTime())
                    .orderStatus(order.getOrderStatus())
                    .tableId(table != null ? table.getTableId() : null)
                    .tableNumber(table != null ? table.getTableNumber() : null)
                    .area(table != null ? table.getArea() : null)
                    .build();
        }).toList();

        return new ResponseModel(HttpStatus.CREATED, dtos, "Order placed successfully!");
    }


    @Override
    public List<OrderDTO> getOrdersByUser(Long userId) {
        List<Orders> orders = orderRepository.findByUserId(userId);

        if (orders.isEmpty()) return Collections.emptyList();

        return orders.stream().map(order -> OrderDTO.builder()
                .orderId(order.getOrderId())
                .userId(order.getUser().getUserId())
                .email(order.getUser().getEmail())
                .imageUrl(order.getItems().getImageUrl())
                .itemName(order.getItems().getName())
                .price(order.getTotal())
//                .total(order.getTotal())
                .orderDate(order.getOrderDate())
                .orderTime(order.getOrderTime())
                .orderStatus(order.getOrderStatus())
                .tableId(order.getReservation() != null ? order.getReservation().getTable().getTableId() : null)
                .tableNumber(order.getReservation() != null ? order.getReservation().getTable().getTableNumber() : null)
                .area(order.getReservation() != null ? order.getReservation().getTable().getArea() : null)
                .build()).collect(Collectors.toList());
    }

    @Override
    public ResponseModel updateStatus(Long orderId) {
        Orders exisOrders = orderRepository.findById(orderId).orElse(null);

        if (exisOrders.getOrderStatus() == OrderStatus.PENDING) {
            exisOrders.setOrderStatus(OrderStatus.SERVED);
        } else if (exisOrders.getOrderStatus() == OrderStatus.SERVED) {
            exisOrders.setOrderStatus(OrderStatus.COMPLETED);
        } else {
            exisOrders.setOrderStatus(OrderStatus.CANCELLED);
        }

        Orders saveOrder = orderRepository.save(exisOrders);

        return new ResponseModel(HttpStatus.OK,saveOrder.getOrderStatus(),"Status Updated");
    }
}
