package org.example.finalproject.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.example.finalproject.enums.TypeOfService;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

@Entity
@DiscriminatorValue("Service")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
//@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class Service extends Workshop{


    @ElementCollection
    @Size(min = 1)
    @CollectionTable(
            name = "Surnames",
            joinColumns = @JoinColumn(name = "serviceID")
    )
    @Column(name = "surname")
    private Set<String> surnameOfOwners = new HashSet<>();

    @ManyToMany(
            mappedBy = "services",
            fetch = FetchType.LAZY
    )
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @JsonIgnore
    private Set<Dealer> dealers = new HashSet<>();

    @Nullable
    private Integer yearsOfAuthorisation;

    @Enumerated(EnumType.STRING)
    private TypeOfService typeOfService;

    @OneToMany(mappedBy = "service", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @JsonIgnore
    private Set<RepairNote> repairNotes = new HashSet<>();

    @ElementCollection
    @CollectionTable(
            name = "deliveryCompanies",
            joinColumns = @JoinColumn(name = "serviceID")
    )
    @Column(name = "deliveryCompanies")
    @JsonIgnore
    @Nullable
    private Set<String> deliveryCompanies = new HashSet<>();


    public Service( String name, String address, String openHour, String closeHour, @Nullable Integer yearsOfAuthorisation, TypeOfService typeOfService,Set<String> deliveryCompanies) {
        super();
        setName(name);
        setAddress(address);
        setOpenHour(openHour);
        setCloseHour(closeHour);
        setTypeOfService(typeOfService);
        if(typeOfService.equals(TypeOfService.AUTHORIZED)) {
            setYearsOfAuthorisation(yearsOfAuthorisation);
        }
        if(typeOfService.equals(TypeOfService.UNAUTHORIZED)) {
            setDeliveryCompanies(deliveryCompanies);
        }
    }

    public void reviewARepairNote(RepairNote repairNote){
        System.out.println("Making a repair note");
        if(repairNote == null){
            throw new IllegalArgumentException("Repair note cannot be null");
        }
        if(!repairNotes.contains(repairNote)){
            throw new IllegalArgumentException("Repair note does not exist");
        }
        repairNotes.remove(repairNote);
    }
    public void makeARepair(Car car, String description){
        if(!typeOfService.equals(TypeOfService.UNAUTHORIZED)){
            throw new IllegalArgumentException("Type of service is not unauthorized");
        }
        if(car == null){
            throw new IllegalArgumentException("Car cannot be null");
        }
        if(description == null){
            throw new IllegalArgumentException("Description cannot be null");
        }
        System.out.println("Making a repair " + description);
        orderParts(car);
        car.setPrice(car.getPrice().multiply(BigDecimal.valueOf(1.01)));
        returnCarToOwner();
    }
    public void makeAWarrantyReview(Car car){
        if(!typeOfService.equals(TypeOfService.AUTHORIZED)){
            throw new IllegalArgumentException("Type of service is not authorised");
        }
        if(car == null){
            throw new IllegalArgumentException("Car cannot be null");
        }

        System.out.println("Making a repair ");
        car.setPrice(car.getPrice().multiply(BigDecimal.valueOf(1.1)));
        returnCarToOwner();
    }

    @Override
    public void orderParts(Car car) {
        System.out.println("Order parts for " + car);
        int chance = (int)(Math.random()*10);
        if(chance <= 9){
            System.out.println("Completed");
        }
        else{
            System.out.println("Failed");
        }
    }

    @Override
    public void returnCarToOwner() {
        System.out.println("Your car is mechanicly repaired");

    }

    public void makeServiceAuthorisation(int yearsOfAuthorisation) {
        if(typeOfService.equals(TypeOfService.UNAUTHORIZED)){
            setTypeOfService(TypeOfService.AUTHORIZED);
            deliveryCompanies.clear();
            setDeliveryCompanies(null);
            setYearsOfAuthorisation(yearsOfAuthorisation);
        }
        setYearsOfAuthorisation(yearsOfAuthorisation);
    }

    public void setYearsOfAuthorisation(@Nullable Integer yearsOfAuthorisation) {
        if(yearsOfAuthorisation == null && typeOfService.equals(TypeOfService.AUTHORIZED)){
            throw new IllegalArgumentException("Type of service is not unauthorized");
        }
        if(typeOfService.equals(TypeOfService.AUTHORIZED)&&yearsOfAuthorisation <0){
            throw new IllegalArgumentException("Type of service is not unauthorized");
        }
        this.yearsOfAuthorisation = yearsOfAuthorisation;
    }

    public void setDeliveryCompanies(@Nullable Set<String> deliveryCompanies) {
        if(deliveryCompanies == null && typeOfService.equals(TypeOfService.UNAUTHORIZED)){
            throw new IllegalArgumentException("Type of service is not unauthorized");

        }
        this.deliveryCompanies = deliveryCompanies;
    }
}
