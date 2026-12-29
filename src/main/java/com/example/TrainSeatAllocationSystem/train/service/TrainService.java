package com.example.TrainSeatAllocationSystem.train.service;


import com.example.TrainSeatAllocationSystem.coach.dtos.CoachResponseDto;
import com.example.TrainSeatAllocationSystem.train.dtos.TrainResponseDto;
import com.example.TrainSeatAllocationSystem.train.entity.TrainEntity;
import com.example.TrainSeatAllocationSystem.train.repository.TrainRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TrainService {

    private TrainRepository trainRepository;



    @Transactional
    public TrainEntity createTrain(TrainEntity trainEntity){
        return trainRepository.save(trainEntity);
    }

    public TrainResponseDto getTrain(Long trainId){
        TrainEntity trainEntity = trainRepository.findById(trainId).orElseThrow(()-> new RuntimeException("While getting train by Id, Train Not Find"));
        TrainResponseDto trainResponseDto = dto(trainEntity);
        return trainResponseDto;
    }


    public List<CoachResponseDto> getCoaches(Long id){
        TrainEntity trainEntity = trainRepository.findById(id).orElseThrow(()-> new RuntimeException("Train is not found by id, Coaches not exist"));
        return trainEntity
                .getCoaches().stream().
                map(coachEntity -> new CoachResponseDto(
                coachEntity.getId(),
                coachEntity.getCoachName()
        ))
                .toList();

    }
    private TrainResponseDto dto(TrainEntity trainEntity){

        TrainResponseDto trainResponseDto = new TrainResponseDto();
        trainResponseDto.setSource(trainEntity.getSource());
        trainResponseDto.setDestination(trainEntity.getDestination());
        trainResponseDto.setId(trainEntity.getId());
        trainResponseDto.setTrainNumber(trainEntity.getTrainNo());
        trainResponseDto.setTrainName(trainEntity.getTrainName());
        trainResponseDto.setArrivalTime(trainEntity.getArrivalTime());
        trainResponseDto.setStartTime(trainEntity.getDepartureTime());
        return trainResponseDto;
    }
}
