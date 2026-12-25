package bg.tues.rocketsim.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "engines")
public class Engine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(name = "thrust_n", nullable = false)
    private double thrustN;

    @Column(name = "isp_s", nullable = false)
    private double ispS;

    @Column(name = "mass_kg", nullable = false)
    private double massKg;

    protected Engine() {
    }

    public Engine(String name, double thrustN, double ispS, double massKg) {
        this.name = name;
        this.thrustN = thrustN;
        this.ispS = ispS;
        this.massKg = massKg;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public double getThrustN() { return thrustN; }
    public double getIspS() { return ispS; }
    public double getMassKg() { return massKg; }
}
