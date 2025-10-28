package org.example.finalproject.model;

import jakarta.annotation.Nullable;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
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
public class PassengerCar extends Car {
    @Min(1)
    @Max(8)
    private int numberOfKidsAllowed;

    public PassengerCar(String VIN, String brand, String model, int capacity, int power, BigDecimal price, LocalDate productionDate, String surnameOfConstructor, @Nullable String surnameOfCoConstructor, Set<String> equipment, Set<FuelType> fuelTypes, @Nullable Integer batteryRange, @Nullable Double fuelConsumption, @Nullable Integer batteryCapacity, @Nullable Integer fuelCapacity, @Nullable Double EVConsumption, int numberOfKidsAllowed) {
        super(VIN, brand, model, capacity, power, price, productionDate, surnameOfConstructor, surnameOfCoConstructor, equipment, fuelTypes, batteryRange, fuelConsumption, batteryCapacity, fuelCapacity, EVConsumption);
        setNumberOfKidsAllowed(numberOfKidsAllowed);
    }

    public PassengerCar(String VIN, String brand, String model, int capacity, int power, BigDecimal price, LocalDate productionDate, String surnameOfConstructor, Set<String> equipment, Set<FuelType> fuelTypes, @Nullable Integer batteryRange, @Nullable Double fuelConsumption, @Nullable Integer batteryCapacity, @Nullable Integer fuelCapacity, @Nullable Double EVConsumption, int numberOfKidsAllowed) {
        super(VIN, brand, model, capacity, power, price, productionDate, surnameOfConstructor, equipment, fuelTypes, batteryRange, fuelConsumption, batteryCapacity, fuelCapacity, EVConsumption);
        setNumberOfKidsAllowed(numberOfKidsAllowed);
    }
    public void kidsGoTo(int numberOfKids){
        if(numberOfKids>this.numberOfKidsAllowed){
            throw new IllegalArgumentException("Number of kids exceeds number of allowed values");
        }
        System.out.println("Kids can go");
    }
}
