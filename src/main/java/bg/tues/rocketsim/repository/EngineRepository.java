package bg.tues.rocketsim.repository;

import bg.tues.rocketsim.entity.Engine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EngineRepository extends JpaRepository<Engine, Integer> {
}
