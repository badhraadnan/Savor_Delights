package com.resturent.savorDelights.repo;

import com.resturent.savorDelights.Enum.Status;
import com.resturent.savorDelights.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface categoryRepo extends JpaRepository<Category,Long> {
    Optional<Category> findByName(String name);
    List<Category> findAllByStatus(Status status);
    Optional<Category> findByCatIdAndStatus(long id, Status status);
}
