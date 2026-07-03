package sw.pp.models;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "managers")
@DiscriminatorValue("MANAGER")
public class Manager extends Employee {

    public Manager(String name, String surname, BigDecimal salary) {
        super(name, surname, salary);
    }

    @Override
    public String getRole() {
        return "MANAGER";
    }
}
