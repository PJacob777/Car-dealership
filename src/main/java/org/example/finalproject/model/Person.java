package org.example.finalproject.model;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.finalproject.enums.PersonType;
import jakarta.persistence.*;
import lombok.*;
import org.example.finalproject.enums.PersonType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @ElementCollection(targetClass = PersonType.class, fetch = FetchType.LAZY)
    @CollectionTable(
            name = "person_role",
            joinColumns = @JoinColumn(name = "person_id")
    )
    @NotNull
    @Enumerated(EnumType.STRING)
    private Set<PersonType> personTypes = EnumSet.noneOf(PersonType.class);

    @Column(unique = true)
    private String PESEL;

    @NotBlank
    private String name;

    @NotBlank
    private String surname;

    private LocalDate birthDate;

    @Nullable
    private String workerNumber;
    @Nullable
    private BigDecimal pension;
    private static int maxIncreaseOfDiscount = 40;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "biznesConsultID")
    @Nullable
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private BiznesConsultant biznesConsultant;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "individualConsultID")
    @Nullable
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private IndividualConsultant individualConsultant;

    private Integer personalDiscount;

    @OneToMany(
            mappedBy = "owner",
            fetch = FetchType.LAZY
    )
    private List<Car> cars;

    @OneToMany(mappedBy = "person", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<RepairNote> repairNotes = new HashSet<>();

    public Person(String name, String surname, String pesel, LocalDate birthday, EnumSet<PersonType> personTypes,String workerNumber, BigDecimal pension, Integer personalDiscount) {
        setName(name);
        setSurname(surname);
        setPersonTypes(personTypes);
        setBirthDate(birthday);
        setPESEL(pesel);
        if(personTypes.contains(PersonType.WORKER)){
            setWorkerNumber(workerNumber);
            setPension(pension);
        }
        if(personTypes.contains(PersonType.CLIENT)){
            setPersonalDiscount(personalDiscount);
        }
    }

    public void setBirthDate(LocalDate birthDate) {
        if (birthDate == null) {
            throw new IllegalArgumentException("birthDate cannot be null");
        }
        if(LocalDate.now().getYear()-birthDate.getYear()<18) {
            throw new IllegalArgumentException("birthDate cannot be before 18");
        }
        this.birthDate = birthDate;
    }


    public void setWorkerNumber(@Nullable String workerNumber) {
        if(personTypes.contains(PersonType.WORKER)&&workerNumber==null) {
            throw new IllegalArgumentException("person type is not WORKER");
        }
        this.workerNumber = workerNumber;
    }


    public void setPension(@Nullable BigDecimal pension) {
        if(!personTypes.contains(PersonType.WORKER)&&pension == null) {
            throw new IllegalArgumentException("person type is not WORKER");
        }
        this.pension = pension;
    }


    public void setPersonalDiscount(Integer personalDiscount) {
        if(personTypes.contains(PersonType.CLIENT)&&personalDiscount == null) {
            throw new IllegalArgumentException("person type is not CLIENT");
        }
        if(personTypes.contains(PersonType.CLIENT)) {
            if (!((personalDiscount - this.personalDiscount) < 0)) {
                if (((personalDiscount - this.personalDiscount) / this.personalDiscount) * 100 > maxIncreaseOfDiscount) {
                    throw new IllegalArgumentException("personalDiscount is greater than maxIncreaseOfDiscount");
                }
            }
        }
        this.personalDiscount = personalDiscount;
    }
    public void makeOrder(Car car, Dealer dealer, BigDecimal cost, LocalDate startDate, LocalDate endDate){
        if(!personTypes.contains(PersonType.WORKER)){
            throw new IllegalArgumentException("personType is not WORKER");
        }
        new Order(car, dealer, cost, startDate, endDate);
    }
    public void makeRepairOrder(Person owner, String description, Service service, LocalDate startDate, LocalDate endDate){
        if(!personTypes.contains(PersonType.WORKER)){
            throw new IllegalArgumentException("personType is not WORKER");
        }
        new RepairNote(owner,service,startDate,endDate,description);
    }
    public static void setMaxIncreaseOfDiscount(int maxIncreaseOfDiscount) {
        if(maxIncreaseOfDiscount < 0 || maxIncreaseOfDiscount > 100) {
            throw new IllegalArgumentException("maxIncreaseOfDiscount must be between 0 and 100");
        }
        Person.maxIncreaseOfDiscount = maxIncreaseOfDiscount;
    }
    public void setIndividualConsultant(IndividualConsultant individualConsultant) {
        if(!personTypes.contains(PersonType.CLIENT)){
            throw new IllegalArgumentException("Person type is not client");
        }
        if(biznesConsultant !=null){
            throw new IllegalArgumentException("You already have a consultant");
        }
        if(individualConsultant == null){
            throw new IllegalArgumentException("individualConsultant cannot be null");
        }
        individualConsultant.getPersons().add(this);
        this.individualConsultant = individualConsultant;
    }
    public void removeIndividualConsultant() {
        if(!personTypes.contains(PersonType.CLIENT)){
            throw new IllegalArgumentException("Person type is not client");
        }
        if(individualConsultant == null){
            throw new IllegalArgumentException("individualConsultant cannot be null");
        }
        individualConsultant.getPersons().remove(this);
        this.individualConsultant = null;
    }

    public void setBusinessConsulant(BiznesConsultant businessConsulant) {
        if(!personTypes.contains(PersonType.CLIENT)){
            throw new IllegalArgumentException("Person type is not client");
        }
        if(individualConsultant !=null){
            throw new IllegalArgumentException("You already have a consultant");
        }
        if(businessConsulant == null){
            throw new IllegalArgumentException("businessConsulant cannot be null");
        }
        businessConsulant.getPersons().add(this);
        this.biznesConsultant = businessConsulant;
    }
    public void removeBusinessConsultant() {
        if(!personTypes.contains(PersonType.CLIENT)){
            throw new IllegalArgumentException("Person type is not client");
        }
        if(biznesConsultant == null){
            throw new IllegalArgumentException("businessConsultant cannot be null");
        }
        biznesConsultant.getPersons().remove(this);
        this.biznesConsultant = null;
    }

    public static void assignRole(Person person, EnumSet<PersonType> personTypes,String workerNumber, BigDecimal pension, int personalDiscount) {
        if(personTypes.contains(PersonType.WORKER)){
            person.setWorkerNumber(workerNumber);
            person.setPension(pension);
        }
        if(personTypes.contains(PersonType.CLIENT)){
            person.setPersonalDiscount(personalDiscount);
        }
        person.setPersonTypes(personTypes);
    }
    public static Person createWorker(String name, String surname, String pesel, LocalDate birthday,String workerNumber, BigDecimal pension){
        return new Person(name,surname,pesel,birthday,EnumSet.of(PersonType.WORKER),workerNumber,pension,null);
    }
    public static Person createClient(String name, String surname, String pesel, LocalDate birthday, int personalDiscount){
        return new Person(name,surname,pesel,birthday,EnumSet.of(PersonType.CLIENT),null,null,personalDiscount);
    }
    public static Person createWorkerClient(String name, String surname, String pesel, LocalDate birthday,String workerNumber, BigDecimal pension, int personalDiscount){
        return new Person(name,surname,pesel,birthday,EnumSet.of(PersonType.CLIENT,PersonType.WORKER),workerNumber,pension,personalDiscount);
    }


}
