package com.resturent.savorDelights.service;


import com.resturent.savorDelights.Enum.ReservationStatus;
import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.reservationDTO;

public interface ReservationService {

    ResponseModel createReservation(reservationDTO dto);

    ResponseModel getReservationById(Long id);

    ResponseModel getReservationsByUser(Long userId);

    ResponseModel getReservationsByTable(Long tableId);

    ResponseModel updateReservationStatus(Long reservationId, ReservationStatus status);

    ResponseModel deleteReservation(Long id);
}

