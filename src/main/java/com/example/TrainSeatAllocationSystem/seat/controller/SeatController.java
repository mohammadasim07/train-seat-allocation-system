package com.example.TrainSeatAllocationSystem.seat.controller;


import com.example.TrainSeatAllocationSystem.seat.entity.SeatEntity;
import com.example.TrainSeatAllocationSystem.seat.service.SeatService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/seat")
@AllArgsConstructor
public class SeatController {
    private SeatService seatService;


    @PostMapping("/{bay}")
    public ResponseEntity<String> createSeat(@RequestBody SeatEntity seatEntity, @PathVariable Long bay){
        seatService.createSeat(seatEntity, bay);
        return ResponseEntity.ok("Seat is created");
    }


}
