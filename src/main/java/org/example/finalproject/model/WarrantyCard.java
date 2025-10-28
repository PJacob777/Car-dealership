package org.example.finalproject.model;
import org.example.finalproject.enums.WarrantyType;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WarrantyCard {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotBlank
    private String country;
    @NotNull
    @PastOrPresent
    private LocalDate startDate;
    @NotNull
    @Enumerated(EnumType.STRING)
    private WarrantyType warrantyType;
    @NotNull
    @PastOrPresent
    private LocalDate startTime;
    @ManyToOne(optional = false)
    @JoinColumn(name = "carOwnerId", nullable = false, updatable = false) //orphalRemover
    private Car carOwner;
    public LocalDate getEndDate() {
        return startDate.plusYears(Car.getYearsOfWarranty());
    }
}
