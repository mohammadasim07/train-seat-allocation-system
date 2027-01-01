package com.example.TrainSeatAllocationSystem.seat.controller;


import com.example.TrainSeatAllocationSystem.seat.dtos.SeatRequestDto;
import com.example.TrainSeatAllocationSystem.seat.dtos.SeatResponseDto;
import com.example.TrainSeatAllocationSystem.seat.entity.SeatEntity;
import com.example.TrainSeatAllocationSystem.seat.service.SeatService;
import com.example.TrainSeatAllocationSystem.train.entity.TrainEntity;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/seat")
@AllArgsConstructor
public class SeatController {
    private SeatService seatService;


    @PostMapping("/{bayId}")
    public ResponseEntity<SeatResponseDto> createSeat(@Valid @RequestBody SeatRequestDto seat, @PathVariable Long bayId){

        return ResponseEntity.ok(seatService.createSeat(seat, bayId));
    }

}
