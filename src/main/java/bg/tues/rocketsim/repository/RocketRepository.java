package bg.tues.rocketsim.repository;

import bg.tues.rocketsim.entity.Rocket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RocketRepository extends JpaRepository<Rocket, Integer> {
}
