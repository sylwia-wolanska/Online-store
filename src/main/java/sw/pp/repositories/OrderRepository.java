package sw.pp.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sw.pp.models.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}
