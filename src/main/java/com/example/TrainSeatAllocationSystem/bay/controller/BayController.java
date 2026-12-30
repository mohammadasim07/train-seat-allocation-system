package com.example.TrainSeatAllocationSystem.bay.controller;


import com.example.TrainSeatAllocationSystem.bay.entity.BayEntity;
import com.example.TrainSeatAllocationSystem.bay.service.BayService;
import com.example.TrainSeatAllocationSystem.seat.dtos.SeatResponseDto;
import com.example.TrainSeatAllocationSystem.seat.entity.SeatEntity;
import com.example.TrainSeatAllocationSystem.seat.repository.SeatRepository;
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
    public ResponseEntity<String> createBay(@RequestBody BayEntity bayEntity, @PathVariable Long coachId){
        bayService.createBay(bayEntity, coachId);
        return ResponseEntity.ok("Bay created done");
    }

    @GetMapping("/{bayId}/seats")
    public ResponseEntity<List<SeatResponseDto>> getSeat(@PathVariable Long bayId){
        return ResponseEntity.ok(bayService.getSeat(bayId));
    }

}
