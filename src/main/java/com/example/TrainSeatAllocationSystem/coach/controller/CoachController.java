package com.example.TrainSeatAllocationSystem.coach.controller;


import com.example.TrainSeatAllocationSystem.bay.dtos.BayResponseDto;
import com.example.TrainSeatAllocationSystem.coach.dtos.CoachRequestDto;
import com.example.TrainSeatAllocationSystem.coach.dtos.CoachResponseDto;
import com.example.TrainSeatAllocationSystem.coach.entity.CoachEntity;
import com.example.TrainSeatAllocationSystem.coach.service.CoachService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coach")
@AllArgsConstructor
public class CoachController {
    private CoachService coachService;

    @PostMapping("/{trainId}")
    public ResponseEntity<CoachResponseDto> createCoach(@PathVariable Long trainId ,@Valid  @RequestBody CoachRequestDto coach){

        return ResponseEntity.ok(coachService.createCoach(coach, trainId));
    }

    @GetMapping("/{coachId}/bays")
    public ResponseEntity<List<BayResponseDto>> getBays(
            @PathVariable Long coachId) {

        return ResponseEntity.ok(coachService.getBays(coachId));
    }
}
