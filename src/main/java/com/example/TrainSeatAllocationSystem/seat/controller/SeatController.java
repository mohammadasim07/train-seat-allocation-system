package com.example.TrainSeatAllocationSystem.seat.controller;


import com.example.TrainSeatAllocationSystem.seat.entity.SeatEntity;
import com.example.TrainSeatAllocationSystem.seat.service.SeatService;
import com.example.TrainSeatAllocationSystem.train.entity.TrainEntity;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/seat")
@AllArgsConstructor
public class SeatController {
    private SeatService seatService;


    @PostMapping("/{bayId}")
    public ResponseEntity<String> createSeat(@RequestBody SeatEntity seatEntity, @PathVariable Long bayId){
        seatService.createSeat(seatEntity, bayId);
        return ResponseEntity.ok("Seat is created");
    }

}
