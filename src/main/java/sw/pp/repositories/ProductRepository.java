package sw.pp.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sw.pp.models.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
