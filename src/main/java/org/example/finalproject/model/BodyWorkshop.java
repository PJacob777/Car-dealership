package org.example.finalproject.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

@Entity
@DiscriminatorValue("BodyWorkShop")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class BodyWorkshop extends Workshop {
    @ElementCollection
    @CollectionTable(name = "Styles", joinColumns = @JoinColumn(name = "BodyShopID"))
    @Builder.Default
    private Set<String> styleOfRepair = new HashSet<>();
    @ElementCollection
    @CollectionTable(name = "Colors", joinColumns = @JoinColumn(name = "BodyShopID"))
    @Builder.Default
    private Set<String> colors = new HashSet<>();

    @Override
    public void orderParts(Car car) {
        System.out.println("Order parts for " + car);
        int chance = (int)(Math.random()*10);
        if(chance <= 7){
            System.out.println("Completed");
        }
        else{
            System.out.println("Failed");
        }
    }

    @Override
    public void returnCarToOwner() {
        System.out.println("Returned your bodyfixed car");
    }
    public void makeBodyRepair(Car car, String styleOfRepair){
        if(!this.styleOfRepair.contains(styleOfRepair)){
            System.out.println("cant do this");
        }
        else{
            orderParts(car);
            System.out.println("Repairing " + styleOfRepair);
            car.setPrice(car.getPrice().multiply(BigDecimal.valueOf(1.1)));
        }
        returnCarToOwner();
    }
}
