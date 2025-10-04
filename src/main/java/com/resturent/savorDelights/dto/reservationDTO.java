package com.resturent.savorDelights.dto;

import com.resturent.savorDelights.Enum.ReservationStatus;
import com.resturent.savorDelights.entity.Reservation;
import com.resturent.savorDelights.entity.Tables;
import com.resturent.savorDelights.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class reservationDTO {

    private Long reservationId;
    private Long userId;
    private Long tableId;
    private LocalDate reservationDate;
    private LocalTime reservationTime;
    private int noOfGuests;
    private ReservationStatus status;

    public static Reservation toEntity(reservationDTO reservationDTO,User user,Tables table){
        return Reservation.builder()
                .user(user)
                .table(table)
                .reservationDate(LocalDate.now())
                .reservationTime(LocalTime.now())
                .noOfGuests(reservationDTO.getNoOfGuests())
                .status(ReservationStatus.PENDING)
                .build();
    }

    public static reservationDTO toDto(Reservation reservation){
        return reservationDTO.builder()
                .reservationId(reservation.getReservationId())
                .userId(reservation.getUser().getUserId())
                .tableId(reservation.getTable().getTableId())
                .reservationDate(reservation.getReservationDate())
                .reservationTime(reservation.getReservationTime())
                .noOfGuests(reservation.getNoOfGuests())
                .status(reservation.getStatus())
                .build();
    }

}
