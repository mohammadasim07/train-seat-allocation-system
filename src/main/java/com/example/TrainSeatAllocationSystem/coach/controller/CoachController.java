package com.example.TrainSeatAllocationSystem.coach.controller;


import com.example.TrainSeatAllocationSystem.bay.dtos.BayResponseDto;
import com.example.TrainSeatAllocationSystem.coach.entity.CoachEntity;
import com.example.TrainSeatAllocationSystem.coach.service.CoachService;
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
    public ResponseEntity<String> createCoach( @PathVariable Long trainId ,@RequestBody CoachEntity coachEntity){
        coachService.createCoach(coachEntity, trainId);
        return ResponseEntity.ok("Done coach");
    }

    @GetMapping("/{coachId}/bays")
    public ResponseEntity<List<BayResponseDto>> getBays(
            @PathVariable Long coachId) {

        return ResponseEntity.ok(coachService.getBays(coachId));
    }
}
