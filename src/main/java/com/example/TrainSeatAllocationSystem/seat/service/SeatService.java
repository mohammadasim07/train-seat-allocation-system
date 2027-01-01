package com.example.TrainSeatAllocationSystem.seat.service;

import com.example.TrainSeatAllocationSystem.bay.entity.BayEntity;
import com.example.TrainSeatAllocationSystem.bay.repository.BayRepository;
import com.example.TrainSeatAllocationSystem.seat.dtos.SeatRequestDto;
import com.example.TrainSeatAllocationSystem.seat.dtos.SeatResponseDto;
import com.example.TrainSeatAllocationSystem.seat.entity.SeatEntity;
import com.example.TrainSeatAllocationSystem.seat.repository.SeatRepository;
import com.example.TrainSeatAllocationSystem.train.entity.TrainEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@AllArgsConstructor
public class SeatService {

    private SeatRepository seatRepository;
    private BayRepository bayRepository;


    @Transactional
    public SeatResponseDto createSeat(SeatRequestDto seat , Long bayId){
        BayEntity bayEntity = bayRepository.findById(bayId)
                .orElseThrow(
                        ()->new RuntimeException("Bay not found")
                );
        SeatEntity seatEntity = seatDto(seat);
        seatEntity.setBay(bayEntity);
        bayEntity.getSeatList().add(seatEntity);
               seatRepository.save(seatEntity);
       return seatResponseDto(seatEntity);
    }
    private SeatEntity seatDto(SeatRequestDto seatRequestDto){
        SeatEntity seatEntity = new SeatEntity();
        seatEntity.setAvailable(seatRequestDto.getAvailable());
        seatEntity.setBerthType(seatRequestDto.getBerthType());
        seatEntity.setSeatNo(seatRequestDto.getSeatNo());
        return seatEntity;
    }
    private  SeatResponseDto seatResponseDto(SeatEntity seatEntity){

        SeatResponseDto seat = new SeatResponseDto();
        seat.setAvailable(seatEntity.isAvailable());
        seat.setBerthType(seatEntity.getBerthType());
        seat.setSeatNo(seatEntity.getSeatNo());
        seat.setId(seatEntity.getId());
        return seat;
    }

}
