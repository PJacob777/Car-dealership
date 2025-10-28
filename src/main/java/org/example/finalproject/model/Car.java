package org.example.finalproject.model;
import org.example.finalproject.enums.FuelType;


import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.example.finalproject.enums.PersonType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotBlank
    @Size(min=19)
    @Column(unique = true)
    private String VIN;
    @NotBlank(message = "Brand is mandatory")
    @Size(min = 1, max = 25)
    private String brand;
    @NotBlank(message = "Model is mandatory")
    @Size(min = 1, max = 25)
    private String model;
    @NotNull
    @PositiveOrZero
    private int capacity;
    @NotNull
    @Positive
    private int power;
    @Positive
    @NotNull
    private BigDecimal price;
    @PastOrPresent
    @NotNull
    private LocalDate productionDate;

    @NotBlank
    private String surnameOfConstructor;

    @Nullable
    private String surnameOfCoConstructor;

    @Min(1)
    @Max(10)
    private static int yearsOfWarranty = 2;

    @ElementCollection
    @CollectionTable(name = "Equipment", joinColumns = @JoinColumn(name = "Equipment_Id"))
    @Size(min = 1)
    @Builder.Default
    @NotEmpty
    private Set<String> equipment = new HashSet<>();

    @ElementCollection(targetClass = FuelType.class, fetch = FetchType.LAZY)
    @CollectionTable(
            name = "car_fuel",
            joinColumns = @JoinColumn(name = "fuel_id")
    )
    @NotNull
    @Enumerated(EnumType.STRING)
    private Set<FuelType> fuelTypes = EnumSet.noneOf(FuelType.class);

    @Nullable
    @Positive
    private Integer batteryRange;

    @Nullable
    @Positive
    private Double fuelConsumption;

    @Nullable
    @Positive
    private Integer batteryCapacity;

    @Nullable
    @Positive
    private Integer fuelCapacity;

    @Nullable
    @Positive
    private Double EVConsumption;
    @ManyToOne(fetch = FetchType.LAZY)
    private Person owner;
    @OneToMany(mappedBy = "car",cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Order> orders;
    @OneToMany(mappedBy = "carOwner", cascade = CascadeType.REMOVE, orphanRemoval = true)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<WarrantyCard> warrantyCards = new HashSet<>();

    public Car( String VIN, String brand, String model, int capacity, int power, BigDecimal price, LocalDate productionDate, String surnameOfConstructor, @Nullable String surnameOfCoConstructor, Set<String> equipment, Set<FuelType> fuelTypes, @Nullable Integer batteryRange, @Nullable Double fuelConsumption, @Nullable Integer batteryCapacity, @Nullable Integer fuelCapacity, @Nullable Double EVConsumption) {
        setVIN(VIN);
        setBrand(brand);
        setModel(model);
        setCapacity(capacity);
        setPower(power);
        setPrice(price);
        setProductionDate(productionDate);
        setSurnameOfConstructor(surnameOfConstructor);
        setSurnameOfCoConstructor(surnameOfCoConstructor);
        setEquipment(equipment);
        setFuelTypes(fuelTypes);
        if(fuelTypes.contains(FuelType.EV)) {
            this.batteryRange = batteryRange;
            this.batteryCapacity = batteryCapacity;
            this.EVConsumption = EVConsumption;
        }
        if(fuelTypes.contains(FuelType.PETROL)) {
            this.fuelConsumption = fuelConsumption;
            this.fuelCapacity = fuelCapacity;
        }
    }
    public Car( String VIN, String brand, String model, int capacity, int power, BigDecimal price, LocalDate productionDate, String surnameOfConstructor, Set<String> equipment, Set<FuelType> fuelTypes, @Nullable Integer batteryRange, @Nullable Double fuelConsumption, @Nullable Integer batteryCapacity, @Nullable Integer fuelCapacity, @Nullable Double EVConsumption) {
        setVIN(VIN);
        setBrand(brand);
        setModel(model);
        setCapacity(capacity);
        setPower(power);
        setPrice(price);
        setProductionDate(productionDate);
        setSurnameOfConstructor(surnameOfConstructor);
        setSurnameOfCoConstructor(null);
        setEquipment(equipment);
        setFuelTypes(fuelTypes);
        if(fuelTypes.contains(FuelType.EV)) {
            this.batteryRange = batteryRange;
            this.batteryCapacity = batteryCapacity;
            this.EVConsumption = EVConsumption;
        }
        if(fuelTypes.contains(FuelType.PETROL)) {
            this.fuelConsumption = fuelConsumption;
            this.fuelCapacity = fuelCapacity;
        }
    }

    public boolean isOnWarranty(LocalDate productionDate) {
        return ChronoUnit.YEARS.between(productionDate,LocalDate.now())<=yearsOfWarranty;
    }

    public void setProductionDate(LocalDate productionDate) {
        if (productionDate == null) {
            throw new IllegalArgumentException("productionDate cannot be null");
        }
        if (productionDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("productionDate cannot be before now");
        }
        if(productionDate.getYear()<1769){
            throw new IllegalArgumentException("productionDate cannot be before 1769");
        }
        this.productionDate = productionDate;
    }
    public void addEquipment(String equipment) {
        if(equipment==null){
            throw new IllegalArgumentException("equipment cannot be null");
        }
        if(equipment.isBlank()){
            throw new IllegalArgumentException("equipment cannot be blank");
        }
        this.equipment.add(equipment);
    }
    public void removeEquipment(String equipment) {
        if(equipment==null){
            throw new IllegalArgumentException("equipment cannot be null");
        }
        if(equipment.isBlank()){
            throw new IllegalArgumentException("equipment cannot be blank");
        }
        this.equipment.remove(equipment);
    }
    public void charging(){
        if(!fuelTypes.contains(FuelType.EV)){
            throw new IllegalArgumentException("FuelType must be EV");
        }
        System.out.println("charging");
        setBatteryRange(100);
        //Chciałem tu dodać Thread.sleep(), ale nie wiem czy byłoby dobrze ?
    }
    public void batteryReplacement(Integer newBattery){
        if(!fuelTypes.contains(FuelType.EV)){
            throw new IllegalArgumentException("FuelType must be EV");
        }
        System.out.println("batteryReplacement");
        System.out.println("Increasing battery by " + batteryCapacity/newBattery);
    }


    public void setBatteryRange(@Nullable Integer batteryRange) {
        if(fuelTypes.contains(FuelType.EV)&&batteryRange==null){
            throw new IllegalArgumentException("FuelType must be EV");
        }
        if(fuelTypes.contains(FuelType.EV)&&batteryRange<0){
            throw new IllegalArgumentException("FuelType must be EV");
        }
        this.batteryRange = batteryRange;
    }


    public void setEVConsumption(@Nullable Double EVConsumption) {
        if(fuelTypes.contains(FuelType.EV)&&EVConsumption==null){
            throw new IllegalArgumentException("FuelType must be EV");
        }
        if(fuelTypes.contains(FuelType.EV)&&EVConsumption<0){
            throw new IllegalArgumentException("FuelType must be EV");
        }
        this.EVConsumption = EVConsumption;
    }


    public void setBatteryCapacity(@Nullable Integer batteryCapacity) {
        if(fuelTypes.contains(FuelType.EV)&&batteryCapacity==null){
            throw new IllegalArgumentException("FuelType must be EV");
        }
        if(fuelTypes.contains(FuelType.EV)&&batteryCapacity<0){
            throw new IllegalArgumentException("FuelType must be EV");
        }
        this.batteryCapacity = batteryCapacity;
    }


    public void setFuelConsumption(@Nullable Double fuelConsumption) {
        if(fuelTypes.contains(FuelType.PETROL) && fuelConsumption==null){
            throw new IllegalArgumentException("FuelType must be PETROL");
        }
        if(fuelTypes.contains(FuelType.PETROL) && fuelConsumption<0){
            throw new IllegalArgumentException("FuelType must be PETROL");
        }
        this.fuelConsumption = fuelConsumption;
    }


    public void setFuelCapacity(@Nullable Integer fuelCapacity) {
        if(fuelTypes.contains(FuelType.PETROL)&&fuelCapacity==null){
            throw new IllegalArgumentException("FuelType must be PETROL");
        }
        if(fuelTypes.contains(FuelType.PETROL)&&fuelCapacity<0){
            throw new IllegalArgumentException("FuelType must be PETROL");
        }

        this.fuelCapacity = fuelCapacity;
    }
    public void refuel(){
        if(!fuelTypes.contains(FuelType.PETROL)){
            throw new IllegalArgumentException("FuelType must be PETROL");
        }
        setFuelCapacity(100);
    }
    public void makeGreaterFuelBank(Integer fuelBank){
        if(!fuelTypes.contains(FuelType.PETROL)){
            throw new IllegalArgumentException("FuelType must be PETROL");
        }
        if(fuelBank==null){
            throw new IllegalArgumentException("fuelBank cannot be null");
        }
        setFuelCapacity(fuelBank);
    }
    public static int getYearsOfWarranty(){
        return yearsOfWarranty;
    }
}
