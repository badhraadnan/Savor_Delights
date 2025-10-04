package com.resturent.savorDelights.service.IMPL;


import com.resturent.savorDelights.Enum.TableStatus;
import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.reservationDTO;
import com.resturent.savorDelights.entity.Reservation;
import com.resturent.savorDelights.entity.Tables;
import com.resturent.savorDelights.entity.User;
import com.resturent.savorDelights.repo.ReservationRepo;
import com.resturent.savorDelights.repo.TableRepo;
import com.resturent.savorDelights.repo.UserRepository;
import com.resturent.savorDelights.service.ReservationService;
import com.resturent.savorDelights.Enum.ReservationStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ReservationImpl implements ReservationService {

    @Autowired
    private  ReservationRepo reservationRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private  TableRepo tablesRepo;

    @Override
    public ResponseModel createReservation(reservationDTO dto) {
        User user = userRepo.findById(dto.getUserId()).orElse(null);
        Tables table = tablesRepo.findById(dto.getTableId()).orElse(null);

        if (user == null || table == null) {
            return new ResponseModel(HttpStatus.BAD_REQUEST, null, "Invalid user or table ID");
        }

        // Optional: Mark previous reservation as SERVED
        reservationRepo.findTopByUser_UserIdOrderByReservationDateDescReservationTimeDesc(dto.getUserId())
                .ifPresent(existing -> {
                    existing.setStatus(ReservationStatus.PENDING);
                    reservationRepo.save(existing);
                });

        // Create new reservation
        Reservation reservation = reservationDTO.toEntity(dto, user, table);
        Reservation saved = reservationRepo.save(reservation);

        // Mark the table as RESERVED
        table.setStatus(TableStatus.RESERVED);
        tablesRepo.save(table);

        return new ResponseModel(HttpStatus.CREATED, reservationDTO.toDto(saved), "Reservation created successfully");
    }

    @Override
    public ResponseModel getReservationById(Long userId) {
       Reservation reservation = reservationRepo.getReservationByUserId(userId);
        return new ResponseModel(HttpStatus.OK,reservation,"success");

    }

    @Override
    public ResponseModel getReservationsByUser(Long userId) {
        List<Reservation> reservations = reservationRepo.findByUser_UserId(userId);
        List<reservationDTO> dtoList = reservations.stream().map(reservationDTO::toDto).collect(Collectors.toList());
        return new ResponseModel(HttpStatus.OK, dtoList, "User reservations fetched");
    }

    @Override
    public ResponseModel getReservationsByTable(Long tableId) {
        List<Reservation> reservations = reservationRepo.findByTable_TableId(tableId);
        List<reservationDTO> dtoList = reservations.stream().map(reservationDTO::toDto).collect(Collectors.toList());
        return new ResponseModel(HttpStatus.OK, dtoList, "Table reservations fetched");
    }

    @Override
    public ResponseModel updateReservationStatus(Long reservationId, ReservationStatus status) {
        Optional<Reservation> resOpt = reservationRepo.findById(reservationId);
        if (resOpt.isEmpty()) {
            return new ResponseModel(HttpStatus.NOT_FOUND, null, "Reservation not found");
        }

        Reservation reservation = resOpt.get();
        reservation.setStatus(status);

        if (status == ReservationStatus.CONFIRMED) {
            reservation.getTable().setStatus(TableStatus.RESERVED);
        } else {
            reservation.getTable().setStatus(TableStatus.AVAILABLE);
        }

        Reservation saved = reservationRepo.save(reservation);
        return new ResponseModel(HttpStatus.OK, reservationDTO.toDto(saved), "Status updated");
    }

    @Override
    public ResponseModel deleteReservation(Long id) {
        if (!reservationRepo.existsById(id)) {
            return new ResponseModel(HttpStatus.NOT_FOUND, null, "Reservation not found");
        }
        reservationRepo.deleteById(id);
        return new ResponseModel(HttpStatus.OK, null, "Reservation deleted successfully");
    }
}

