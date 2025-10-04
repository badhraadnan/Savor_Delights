package com.resturent.savorDelights.controller;

import com.resturent.savorDelights.Model.ResponseModel;

import com.resturent.savorDelights.dto.OrderDTO;
import com.resturent.savorDelights.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/savor/delights/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/place/{userId}")
    public ResponseModel placeOrder(@PathVariable Long userId) {
        return orderService.placeOrder(userId);
    }

    @GetMapping("/my-orders")
    public ResponseEntity<ResponseModel> getUserOrders(@RequestParam Long userId) {
        List<OrderDTO> orders = orderService.getOrdersByUser(userId);
        return ResponseEntity.ok(new ResponseModel(HttpStatus.OK, orders, "Orders fetched"));
    }

    @PatchMapping("/update-status/{orderId}")
    public ResponseModel updateStatus(@PathVariable Long orderId){
        return orderService.updateStatus(orderId);
    }


}


