package com.example.TrainSeatAllocationSystem.train.controller;


import com.example.TrainSeatAllocationSystem.coach.dtos.CoachResponseDto;
import com.example.TrainSeatAllocationSystem.train.dtos.TrainRequestDto;
import com.example.TrainSeatAllocationSystem.train.dtos.TrainResponseDto;
import com.example.TrainSeatAllocationSystem.train.entity.TrainEntity;
import com.example.TrainSeatAllocationSystem.train.service.TrainService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/train")
@AllArgsConstructor
public class TrainController {

    private TrainService trainService;

    @PostMapping
    public ResponseEntity<TrainEntity> createTrane(@Valid @RequestBody TrainRequestDto trainEntity){

        return ResponseEntity.ok(trainService.createTrain(trainEntity));
    }

    @GetMapping("/{trainId}")
    public ResponseEntity<TrainResponseDto> getTrain(@PathVariable Long trainId){
        return ResponseEntity.ok(trainService.getTrain(trainId));
    }

    @GetMapping("/{trainId}/coaches")
    public ResponseEntity<List<CoachResponseDto>> getCoach(@PathVariable Long trainId){
       return ResponseEntity.ok(trainService.getCoaches(trainId)) ;
    }
}
