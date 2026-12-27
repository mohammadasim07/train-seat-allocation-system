package com.example.TrainSeatAllocationSystem.bay.repository;

import com.example.TrainSeatAllocationSystem.bay.entity.BayEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BayRepository extends JpaRepository<BayEntity, Long> {

   // public Optional<BayEntity> findByBayId(Long bay);
}
