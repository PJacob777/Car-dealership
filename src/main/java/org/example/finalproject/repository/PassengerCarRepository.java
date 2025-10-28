package org.example.finalproject.repository;

import org.example.finalproject.model.PassengerCar;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassengerCarRepository extends JpaRepository<PassengerCar, Integer> {
}
