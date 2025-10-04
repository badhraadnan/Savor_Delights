package com.resturent.savorDelights.repo;

import com.resturent.savorDelights.Enum.Status;
import com.resturent.savorDelights.dto.ItemsFeedDTO;
import com.resturent.savorDelights.entity.Items;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface itemsRepo extends JpaRepository<Items,Long> {

    Page<Items> findAllByStatus(Status status, Pageable pageable);



    Optional<Items> findByItemIdAndStatus(long id,Status status);

    @Query("SELECT new com.resturent.savorDelights.dto.ItemsFeedDTO(" +
            "i.itemId, i.name, c.catId, c.name, i.description, i.price, i.imageUrl) " +
            "FROM Items i JOIN i.category c WHERE i.status = 'ACTIVE'")
    List<ItemsFeedDTO> fetchItemsFeed();

}
