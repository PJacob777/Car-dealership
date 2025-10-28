package org.example.finalproject.repository;

import org.example.finalproject.model.SportsCar;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SportsCarRepository extends JpaRepository<SportsCar, Long> {
}
