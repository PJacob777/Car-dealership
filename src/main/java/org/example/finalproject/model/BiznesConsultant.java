package org.example.finalproject.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class BiznesConsultant {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotBlank
    private String firstName;
    @NotBlank
    private String lastName;
    @ElementCollection
    @CollectionTable(name = "Flots", joinColumns = @JoinColumn(name = "BiznseConsultant_ID"))
    @Builder.Default
    private Set<String> flots = new HashSet<>();
    @ElementCollection
    @CollectionTable(name = "Banks", joinColumns = @JoinColumn(name = "BiznseconsultantID"))
    @Builder.Default
    private Set<String> banks = new HashSet<>();

    @OneToMany(
            mappedBy = "biznesConsultant",
            fetch = FetchType.LAZY
    )
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Person> persons;

    @Min(19)
    @Max(35)
    private static int discountForFlots = 20;
}
