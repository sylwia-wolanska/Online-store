package sw.pp.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sw.pp.models.Worker;

@Repository
public interface WorkerRepository extends JpaRepository<Worker,Long> {
}
