package org.example.finalproject.repository;

import jakarta.validation.constraints.Positive;
import org.example.finalproject.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long> {
    /**
     *
     * @param brand
     * @return zwrqca listę samochodów danej marki
     * Metoda klasowa
     */
    public List<Car> findCarsByBrand(String brand);
    public List<Car> findCarsByBrandAndModel(String brand, String model);
    public List<Car> findCarsByPriceGreaterThan(@Positive BigDecimal priceIsGreaterThan);
}
