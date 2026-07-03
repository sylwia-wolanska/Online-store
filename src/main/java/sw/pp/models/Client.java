package sw.pp.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import jdk.jfr.Name;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "clients")
@DiscriminatorValue("CLIENT")
public class Client extends Person {

    @NotBlank
    @Column(nullable = false, unique = true)
    private String phoneNumber;

    @Email
    @NotBlank
    @Column(nullable = false, unique = true)
    private String emailAddress;

    @OneToMany(mappedBy = "client")
    private List<Order> orders = new ArrayList<>();

    public Client(String name, String surname, String phoneNumber, String emailAddress) {
        super(name, surname);
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
    }

    @Override
    public String getRole() {
        return "CLIENT";
    }

}
