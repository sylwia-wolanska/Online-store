package sw.pp.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "pickup_order")
@DiscriminatorValue("PICKUP")
public class PickupOrder extends Order {

    @NotNull
    @Column(nullable = false)
    private LocalDate dateOfPickup;

    @NotNull
    @Column(nullable = false)
    private LocalTime timeOfPickup;

    public PickupOrder(LocalDate dateOfPickup, LocalTime timeOfPickup) {
        super();
        this.dateOfPickup = dateOfPickup;
        this.timeOfPickup = timeOfPickup;
    }
}
