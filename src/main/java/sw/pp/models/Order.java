package sw.pp.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "orders")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "order_type", discriminatorType = DiscriminatorType.STRING)
public abstract class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus orderStatus = OrderStatus.INITIALIZED;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductQuantity> productQuantities = new ArrayList<>();

    public Order(Client client) {
        this.client = client;
        this.orderStatus = OrderStatus.INITIALIZED;
    }

    public void addProductQuantity(Product product, int quantity) {
        ProductQuantity pq = new ProductQuantity(quantity, this, product);
        productQuantities.add(pq);
    }

    public boolean isPickup() {
        return this instanceof PickupOrder;
    }

    public BigDecimal getTotalPrice() {
        return productQuantities.stream()
                .map(pq -> pq.getProduct().getPrice().multiply(BigDecimal.valueOf(pq.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
