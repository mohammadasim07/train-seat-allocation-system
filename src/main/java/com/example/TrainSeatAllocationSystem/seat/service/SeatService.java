package com.example.TrainSeatAllocationSystem.seat.service;

import com.example.TrainSeatAllocationSystem.bay.entity.BayEntity;
import com.example.TrainSeatAllocationSystem.bay.repository.BayRepository;
import com.example.TrainSeatAllocationSystem.seat.entity.SeatEntity;
import com.example.TrainSeatAllocationSystem.seat.repository.SeatRepository;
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
    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void createSeat(SeatEntity seatEntity , Long bay){
        BayEntity bayEntity = bayRepository.findById(bay)
                .orElseThrow(
                        ()->new RuntimeException("Bay not found")
                );
        seatEntity.setBay(bayEntity);
        bayEntity.getSeatList().add(seatEntity);
        entityManager.persist(seatEntity);
    }
}
