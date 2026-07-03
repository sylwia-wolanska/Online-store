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
@Table(name = "workers")
@DiscriminatorValue("WORKER")
public class Worker extends Employee {

    public Worker(String name, String surname, BigDecimal salary) {
        super(name, surname, salary);
    }

    @Override
    public String getRole() {
        return "WORKER";
    }
}
