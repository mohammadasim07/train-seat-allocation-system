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


    @PostMapping("/{coachId}")
    public ResponseEntity<String> createBay(@RequestBody BayEntity bayEntity, @PathVariable Long coachId){
        bayService.createBay(bayEntity, coachId);
        return ResponseEntity.ok("Bay created done");
    }


}
