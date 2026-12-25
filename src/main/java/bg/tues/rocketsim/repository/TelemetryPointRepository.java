package bg.tues.rocketsim.repository;

import bg.tues.rocketsim.entity.TelemetryPoint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TelemetryPointRepository extends JpaRepository<TelemetryPoint, Integer> {

    // Точките на една симулация, подредени по време, за графиките.
    List<TelemetryPoint> findBySimulationIdOrderByTimeSAsc(Integer simulationId);
}
