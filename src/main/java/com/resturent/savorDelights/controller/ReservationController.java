package com.resturent.savorDelights.controller;



import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.reservationDTO;
import com.resturent.savorDelights.Enum.ReservationStatus;
import com.resturent.savorDelights.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/savor/delights/reservation")
@CrossOrigin(origins = "*")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @PostMapping("/create")
    public ResponseModel createReservation(@RequestBody reservationDTO dto) {
        return reservationService.createReservation(dto);
    }

    @GetMapping("/{id}")
    public ResponseModel getReservation(@PathVariable Long id) {
        return reservationService.getReservationById(id);
    }

    @GetMapping("/user/{userId}")
    public ResponseModel getReservationsByUser(@PathVariable Long userId) {
        return reservationService.getReservationsByUser(userId);
    }

    @GetMapping("/table/{tableId}")
    public ResponseModel getReservationsByTable(@PathVariable Long tableId) {
        return reservationService.getReservationsByTable(tableId);
    }

    @PutMapping("/update-status")
    public ResponseModel updateReservationStatus(@RequestParam Long reservationId, @RequestParam ReservationStatus status) {
        return reservationService.updateReservationStatus(reservationId, status);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseModel deleteReservation(@PathVariable Long id) {
        return reservationService.deleteReservation(id);
    }
}

