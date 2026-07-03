package sw.pp.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.ArrayList;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "delivery_drivers")
@DiscriminatorValue("DELIVERY_DRIVER")
public class DeliveryDriver extends Employee {

    @NotBlank
    @Column(nullable = false, unique = true)
    private String drivingLicenseNumber;

    @OneToMany(mappedBy = "delivery_driver", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Vehicle> vehicles = new ArrayList<>();

    @OneToMany(mappedBy = "delivery_driver")
    private List<DeliveryOrder> deliveryOrders = new ArrayList<>();

    @Override
    public String getRole() {
        return "DELIVERY_DRIVER";
    }

    public void addVehicle(Vehicle vehicle) {
        if (!this.vehicles.contains(vehicle)) {
            vehicles.add(vehicle);
            vehicle.setDeliveryDriver(this);
        }
    }

    public int getMaxNumOfOrdersAtOnce() {
        return vehicles.stream().mapToInt(Vehicle::getMaxOrderLoad).max().orElse(0);
    }
}
