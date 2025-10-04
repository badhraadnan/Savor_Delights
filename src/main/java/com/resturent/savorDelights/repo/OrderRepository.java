package com.resturent.savorDelights.repo;



import com.resturent.savorDelights.Enum.OrderStatus;
import com.resturent.savorDelights.Enum.Status;
import com.resturent.savorDelights.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OrderRepository extends JpaRepository<Orders, Long> {
    @Query("Select o from Orders o where user.userId = :userId")
    List<Orders> findByUserId(@Param("userId") Long userId );
}

