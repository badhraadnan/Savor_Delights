package com.resturent.savorDelights.repo;

import com.resturent.savorDelights.entity.cartItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface cartItemsRepo extends JpaRepository<cartItems,Long> {
    List<cartItems> findByUser_UserId(Long userId);

    void deleteByUser_UserId(Long userId);

}
