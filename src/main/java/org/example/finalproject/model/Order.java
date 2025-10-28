package org.example.finalproject.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "Orders", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"Car_ID", "Dealer_ID"})
})
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @ManyToOne
    @JoinColumn(name ="Car_ID", nullable = false)
    @NotNull
    private Car car;
    @ManyToOne
    @JoinColumn(name = "Dealer_ID", nullable = false)
    @NotNull
    private Dealer dealerCar;
    @NotNull
    private LocalDate startDate;

    @NotNull
    private LocalDate endDate;

    @NotNull
    @Positive
    private BigDecimal cost;

    public Order(Car car, Dealer dealer, BigDecimal cost, LocalDate startDate, LocalDate endDate) {
        setCar(car);
        setDealerCar(dealer);
        setCost(cost);
        setStartDate(startDate);
        setEndDate(endDate);
        dealer.getOrders().add(this);
        car.getOrders().add(this);
    }
}
