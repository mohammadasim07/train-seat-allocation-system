package com.example.TrainSeatAllocationSystem.bay.controller;


import com.example.TrainSeatAllocationSystem.bay.entity.BayEntity;
import com.example.TrainSeatAllocationSystem.bay.service.BayService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bay")
@AllArgsConstructor
public class BayController {
    private BayService bayService;


    @PostMapping("/{coachNo}")
    public ResponseEntity<String> createBay(@RequestBody BayEntity bayEntity, @PathVariable String coachNo){
        bayService.createBay(bayEntity, coachNo);
        return ResponseEntity.ok("Bay created done");
    }


}
