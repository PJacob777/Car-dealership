package org.example.finalproject.model;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RepairNote {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @ManyToOne
    @JoinColumn(name ="Person_ID", nullable = false)
    @NotNull
    private Person person;
    @ManyToOne
    @JoinColumn(name = "Service_ID", nullable = false)
    @NotNull
    private Service service;
    @NotNull
    @FutureOrPresent
    private LocalDate startDate;
    @Nullable
    private LocalDate endDate;
    @NotBlank
    private String description;
    public RepairNote(Person person, Service service, LocalDate startDate, LocalDate endDate,String description) {
        setPerson(person);
        setService(service);
        setDescription(description);
        setStartDate(startDate);
        setEndDate(endDate);
        person.getRepairNotes().add(this);
        service.getRepairNotes().add(this);
    }

    public void setEndDate(@Nullable LocalDate endDate) {
        if(endDate != null) {
            if(endDate.isBefore(startDate)) {
                throw new IllegalArgumentException("End date cannot be before start date");
            }
        }
        this.endDate = endDate;
    }
}
