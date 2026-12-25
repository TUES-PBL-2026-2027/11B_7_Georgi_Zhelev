package bg.tues.rocketsim.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "rockets")
public class Rocket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "payload_mass_kg", nullable = false)
    private double payloadMassKg;

    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private LocalDateTime createdAt;

    // Една ракета има от 1 до 3 степени, подредени по stage_order.
    @OneToMany(mappedBy = "rocket", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("stageOrder")
    private List<Stage> stages = new ArrayList<>();

    protected Rocket() {
    }

    public Rocket(User user, String name, double payloadMassKg) {
        this.user = user;
        this.name = name;
        this.payloadMassKg = payloadMassKg;
    }

    public void addStage(Stage stage) {
        stages.add(stage);
        stage.setRocket(this);
    }

    public Integer getId() { return id; }
    public User getUser() { return user; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPayloadMassKg() { return payloadMassKg; }
    public void setPayloadMassKg(double payloadMassKg) { this.payloadMassKg = payloadMassKg; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<Stage> getStages() { return stages; }
}
