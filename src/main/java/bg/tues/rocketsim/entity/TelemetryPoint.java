package bg.tues.rocketsim.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "telemetry_points")
public class TelemetryPoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "simulation_id", nullable = false)
    private Simulation simulation;

    @Column(name = "t_s", nullable = false)
    private double timeS;

    @Column(name = "altitude_m", nullable = false)
    private double altitudeM;

    @Column(name = "velocity_ms", nullable = false)
    private double velocityMs;

    @Column(name = "acceleration_ms2", nullable = false)
    private double accelerationMs2;

    @Column(name = "mass_kg", nullable = false)
    private double massKg;

    protected TelemetryPoint() {
    }

    public TelemetryPoint(Simulation simulation, double timeS, double altitudeM,
                          double velocityMs, double accelerationMs2, double massKg) {
        this.simulation = simulation;
        this.timeS = timeS;
        this.altitudeM = altitudeM;
        this.velocityMs = velocityMs;
        this.accelerationMs2 = accelerationMs2;
        this.massKg = massKg;
    }

    public Integer getId() { return id; }
    public Simulation getSimulation() { return simulation; }
    public double getTimeS() { return timeS; }
    public double getAltitudeM() { return altitudeM; }
    public double getVelocityMs() { return velocityMs; }
    public double getAccelerationMs2() { return accelerationMs2; }
    public double getMassKg() { return massKg; }
}
