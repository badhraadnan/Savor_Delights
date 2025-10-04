package com.resturent.savorDelights.repo;

import com.resturent.savorDelights.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReservationRepo extends JpaRepository<Reservation,Long> {


    List<Reservation> findByUser_UserId(Long userId);

    List<Reservation> findByTable_TableId(Long tableId);

    Optional<Reservation> findTopByUser_UserIdOrderByReservationDateDescReservationTimeDesc(Long userId);

    @Query(value = "select r.reservation_id,t.table_id,t.table_number,t.area,r.reservation_date,r.reservation_time,r.status " +
            "from reservation as r left join " +
            "tables as t on r.table_id = t.table_id " +
            "where r.user_id = :userId And r.reservation_date = current_date()",nativeQuery = true)
    Reservation getReservationByUserId(@Param("userId") Long userId);
}
