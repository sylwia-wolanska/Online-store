package sw.pp.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sw.pp.models.Manager;

@Repository
public interface ManagerRepository extends JpaRepository<Manager,Long> {
}
