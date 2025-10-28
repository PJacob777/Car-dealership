package org.example.finalproject.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.example.finalproject.enums.TypeOfCarwash;
import org.example.finalproject.interfaces.ICarWash;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
@Entity
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorValue("Detailer")
public class Detailer extends BodyWorkshop implements ICarWash {

    @Enumerated(EnumType.STRING)
    private TypeOfCarwash typeOfCarwash;
    @ElementCollection
    @CollectionTable(name = "Detergents", joinColumns = @JoinColumn(name = "detergent_ID"))
    @Builder.Default
    private Set<String> detergents = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "CollabCompanies", joinColumns = @JoinColumn(name = "collab_ID"))
    @Builder.Default
    private Set<String> collabCompanies = new HashSet<>();

    @Override
    public void washACar(Car car) {
        System.out.println("Car was washed by specialist " + car);
    }
    public void protectYourCar(Car car, String typeOfProtection) {
        System.out.println("protectYourCar" + car + " with " + typeOfProtection);
        car.setPrice(car.getPrice().multiply(BigDecimal.valueOf(1.01)));
        washACar(car);
        returnCarToOwner();
    }
}
