package com.example.TrainSeatAllocationSystem.seat.repository;


import com.example.TrainSeatAllocationSystem.seat.entity.SeatEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeatRepository extends JpaRepository<SeatEntity, Long > {
}
