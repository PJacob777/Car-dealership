package org.example.finalproject.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(
        name = "DTYPE",
        discriminatorType = DiscriminatorType.STRING
)
@SuperBuilder
public abstract class Workshop {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long ID;
    @NotBlank
    private String name;
    @NotBlank
    private String address;
    @NotBlank
    private String openHour;
    @NotBlank
    private String closeHour;
    public abstract void orderParts(Car car);
    public abstract void returnCarToOwner();
}
