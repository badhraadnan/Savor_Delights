package com.resturent.savorDelights.repo;

import com.resturent.savorDelights.entity.Tables;
import com.resturent.savorDelights.Enum.Area;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TableRepo extends JpaRepository<Tables, Long> {
    List<Tables> findByArea(Area area);

    Optional<Tables> findByTableNumber(String tableNumber);
    Optional<Tables> findFirstByStatus(String status);



}
