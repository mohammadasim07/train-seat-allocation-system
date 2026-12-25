package com.example.TrainSeatAllocationSystem.coach.controller;


import com.example.TrainSeatAllocationSystem.coach.entity.CoachEntity;
import com.example.TrainSeatAllocationSystem.coach.service.CoachService;
import lombok.AllArgsConstructor;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/coach")
@AllArgsConstructor
public class CoachController {
    private CoachService coachService;

    @PostMapping("/{train}")
    public ResponseEntity<String> createCoach( @PathVariable int train ,@RequestBody CoachEntity coachEntity){
        coachService.createCoach(coachEntity, train);
        return ResponseEntity.ok("Done coach");
    }
}
