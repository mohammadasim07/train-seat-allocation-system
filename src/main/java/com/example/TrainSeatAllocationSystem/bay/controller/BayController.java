package com.example.TrainSeatAllocationSystem.bay.controller;


import com.example.TrainSeatAllocationSystem.bay.dtos.BayRequestDto;
import com.example.TrainSeatAllocationSystem.bay.dtos.BayResponseDto;
import com.example.TrainSeatAllocationSystem.bay.entity.BayEntity;
import com.example.TrainSeatAllocationSystem.bay.repository.BayRepository;
import com.example.TrainSeatAllocationSystem.bay.service.BayService;
import com.example.TrainSeatAllocationSystem.seat.dtos.SeatResponseDto;
import com.example.TrainSeatAllocationSystem.seat.entity.SeatEntity;
import com.example.TrainSeatAllocationSystem.seat.repository.SeatRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bay")
@AllArgsConstructor
public class BayController {
    private BayService bayService;


    @PostMapping("/{coachId}")
    public ResponseEntity<BayResponseDto> createBay(@Valid @RequestBody BayRequestDto bay, @PathVariable Long coachId){
        return ResponseEntity.ok( bayService.createBay(bay, coachId));
    }

    @GetMapping("/{bayId}/seats")
    public ResponseEntity<List<SeatResponseDto>> getSeat(@PathVariable Long bayId){
        return ResponseEntity.ok(bayService.getSeat(bayId));
    }

}
