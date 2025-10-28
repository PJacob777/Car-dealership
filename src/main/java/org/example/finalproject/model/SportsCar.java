package org.example.finalproject.model;

import jakarta.annotation.Nullable;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.example.finalproject.enums.FuelType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

@Entity
@Data
//@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class SportsCar extends Car {
    private int numberOfLaunchControl;
    public void launchControl(){
        if(numberOfLaunchControl > 100){
            throw new IllegalArgumentException("Return to service");
        }
        numberOfLaunchControl++;
        System.out.println("Launching ...");
        System.out.println("Number of launch control: " + numberOfLaunchControl);
    }

    public SportsCar(String VIN, String brand, String model, int capacity, int power, BigDecimal price, LocalDate productionDate, String surnameOfConstructor, @Nullable String surnameOfCoConstructor, Set<String> equipment, Set<FuelType> fuelTypes, @Nullable Integer batteryRange, @Nullable Double fuelConsumption, @Nullable Integer batteryCapacity, @Nullable Integer fuelCapacity, @Nullable Double EVConsumption) {
        super(VIN, brand, model, capacity, power, price, productionDate, surnameOfConstructor, surnameOfCoConstructor, equipment, fuelTypes, batteryRange, fuelConsumption, batteryCapacity, fuelCapacity, EVConsumption);
        this.numberOfLaunchControl = 0;
    }

    public SportsCar(String VIN, String brand, String model, int capacity, int power, BigDecimal price, LocalDate productionDate, String surnameOfConstructor, Set<String> equipment, Set<FuelType> fuelTypes, @Nullable Integer batteryRange, @Nullable Double fuelConsumption, @Nullable Integer batteryCapacity, @Nullable Integer fuelCapacity, @Nullable Double EVConsumption) {
        super(VIN, brand, model, capacity, power, price, productionDate, surnameOfConstructor, equipment, fuelTypes, batteryRange, fuelConsumption, batteryCapacity, fuelCapacity, EVConsumption);
        this.numberOfLaunchControl = 0;
    }
}
