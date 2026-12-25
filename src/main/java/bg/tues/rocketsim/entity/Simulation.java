package bg.tues.rocketsim.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "simulations")
public class Simulation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "rocket_id", nullable = false)
    private Rocket rocket;

    @Column(name = "launch_angle_deg", nullable = false)
    private double launchAngleDeg;

    @Column(name = "time_step_s", nullable = false)
    private double timeStepS;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SimulationStatus status = SimulationStatus.QUEUED;

    // Резултатите са празни (NULL), докато симулацията не завърши.
    @Column(name = "max_altitude_m")
    private Double maxAltitudeM;

    @Column(name = "max_velocity_ms")
    private Double maxVelocityMs;

    @Column(name = "reached_orbit")
    private Boolean reachedOrbit;

    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private LocalDateTime createdAt;

    protected Simulation() {
    }

    public Simulation(Rocket rocket, double launchAngleDeg, double timeStepS) {
        this.rocket = rocket;
        this.launchAngleDeg = launchAngleDeg;
        this.timeStepS = timeStepS;
    }

    public Integer getId() { return id; }
    public Rocket getRocket() { return rocket; }
    public double getLaunchAngleDeg() { return launchAngleDeg; }
    public double getTimeStepS() { return timeStepS; }
    public SimulationStatus getStatus() { return status; }
    public void setStatus(SimulationStatus status) { this.status = status; }
    public Double getMaxAltitudeM() { return maxAltitudeM; }
    public void setMaxAltitudeM(Double maxAltitudeM) { this.maxAltitudeM = maxAltitudeM; }
    public Double getMaxVelocityMs() { return maxVelocityMs; }
    public void setMaxVelocityMs(Double maxVelocityMs) { this.maxVelocityMs = maxVelocityMs; }
    public Boolean getReachedOrbit() { return reachedOrbit; }
    public void setReachedOrbit(Boolean reachedOrbit) { this.reachedOrbit = reachedOrbit; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
