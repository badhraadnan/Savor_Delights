package com.resturent.savorDelights.service;

import com.resturent.savorDelights.Enum.OrderStatus;
import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.OrderDTO;
import com.resturent.savorDelights.entity.Orders;

import java.util.List;

public interface OrderService {
    ResponseModel placeOrder(Long userId);

    List<OrderDTO> getOrdersByUser(Long userId);

    ResponseModel updateStatus(Long orderId);

}
