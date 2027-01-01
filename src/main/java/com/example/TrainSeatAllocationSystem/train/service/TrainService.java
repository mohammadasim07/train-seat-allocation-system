package com.example.TrainSeatAllocationSystem.train.service;


import com.example.TrainSeatAllocationSystem.coach.dtos.CoachResponseDto;
import com.example.TrainSeatAllocationSystem.train.dtos.TrainRequestDto;
import com.example.TrainSeatAllocationSystem.train.dtos.TrainResponseDto;
import com.example.TrainSeatAllocationSystem.train.entity.TrainEntity;
import com.example.TrainSeatAllocationSystem.train.repository.TrainRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
@AllArgsConstructor
public class TrainService {

    private TrainRepository trainRepository;


    @Transactional
    public TrainEntity createTrain(TrainRequestDto trainEntity) {
        TrainEntity trainEntity1 = dtoRequest(trainEntity);
        return trainRepository.save(trainEntity1);
    }

    public TrainResponseDto getTrain(Long trainId) {
        TrainEntity trainEntity = trainRepository.findById(trainId).orElseThrow(() -> new RuntimeException("While getting train by Id, Train Not Find"));
        TrainResponseDto trainResponseDto = dto(trainEntity);
        return trainResponseDto;
    }


    public List<CoachResponseDto> getCoaches(Long id) {
        TrainEntity trainEntity = trainRepository.findById(id).orElseThrow(() -> new RuntimeException("Train is not found by id, Coaches not exist"));
        return trainEntity
                .getCoaches().stream().
                map(coachEntity -> new CoachResponseDto(
                        coachEntity.getId(),
                        coachEntity.getCoachName(),
                        trainEntity.getTrainNo()
                ))
                .toList();

    }

    private TrainResponseDto dto(TrainEntity trainEntity) {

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

    private TrainEntity dtoRequest(TrainRequestDto trainEntity) {

        TrainEntity train = new TrainEntity();
        train.setSource(trainEntity.getSource());
        train.setDestination(trainEntity.getDestination());

        train.setTrainNo(trainEntity.getTrainNumber());
        train.setTrainName(trainEntity.getTrainName());
        train.setArrivalTime(trainEntity.getArrivalTime());
        train.setDepartureTime(trainEntity.getDepartureTime());
        return train;
    }
}