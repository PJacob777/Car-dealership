package org.example.finalproject.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.example.finalproject.enums.TypeOfCarwash;
import org.example.finalproject.interfaces.ICarWash;

import java.util.HashSet;
import java.util.Set;

@Entity
@DiscriminatorValue("CarWash")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
//@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class Carwash extends Workshop implements ICarWash {

    @Enumerated(EnumType.STRING)
    private TypeOfCarwash typeOfCarwash;
    @ElementCollection
    @CollectionTable(name = "Detergents", joinColumns = @JoinColumn(name = "detergent_ID"))
    @Builder.Default
    private Set<String> detergents = new HashSet<>();

    @Override
    public void washACar(Car car) {
        System.out.println("Washing " + car);
        orderParts(car);
        returnCarToOwner();

    }

    @Override
    public void orderParts(Car car) {
        System.out.println("Order parts for " + car);
        int chance = (int)(Math.random()*10);
        if(chance <= 10){
            System.out.println("Completed");
        }
        else{
            System.out.println("Failed");
        }
    }

    @Override
    public void returnCarToOwner() {
        System.out.println("Your car have been cleaned");
    }
}
