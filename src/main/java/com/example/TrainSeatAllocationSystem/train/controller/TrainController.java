package com.example.TrainSeatAllocationSystem.train.controller;


import com.example.TrainSeatAllocationSystem.train.entity.TrainEntity;
import com.example.TrainSeatAllocationSystem.train.service.TrainService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/train")
@AllArgsConstructor
public class TrainController {

    private TrainService trainService;

    @PostMapping
    public ResponseEntity<String> createTrane(@RequestBody TrainEntity trainEntity){
        trainService.createTrain(trainEntity);
        return ResponseEntity.ok("Train saved");
    }
}
