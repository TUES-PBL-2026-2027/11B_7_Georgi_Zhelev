package bg.tues.rocketsim.repository;

import bg.tues.rocketsim.entity.Simulation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SimulationRepository extends JpaRepository<Simulation, Integer> {
}
