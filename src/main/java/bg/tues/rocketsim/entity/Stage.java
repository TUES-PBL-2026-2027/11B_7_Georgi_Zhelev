package bg.tues.rocketsim.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "stages")
public class Stage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "rocket_id", nullable = false)
    private Rocket rocket;

    @ManyToOne(optional = false)
    @JoinColumn(name = "engine_id", nullable = false)
    private Engine engine;

    @Column(name = "stage_order", nullable = false)
    private int stageOrder;

    @Column(name = "dry_mass_kg", nullable = false)
    private double dryMassKg;

    @Column(name = "fuel_mass_kg", nullable = false)
    private double fuelMassKg;

    protected Stage() {
    }

    public Stage(Engine engine, int stageOrder, double dryMassKg, double fuelMassKg) {
        this.engine = engine;
        this.stageOrder = stageOrder;
        this.dryMassKg = dryMassKg;
        this.fuelMassKg = fuelMassKg;
    }

    void setRocket(Rocket rocket) { this.rocket = rocket; }

    public Integer getId() { return id; }
    public Rocket getRocket() { return rocket; }
    public Engine getEngine() { return engine; }
    public int getStageOrder() { return stageOrder; }
    public double getDryMassKg() { return dryMassKg; }
    public double getFuelMassKg() { return fuelMassKg; }
}
