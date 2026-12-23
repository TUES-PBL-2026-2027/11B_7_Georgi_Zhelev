-- RocketSim: схема на базата данни (MySQL 8)
-- Пуска се при всяко стартиране на приложението, затова е с IF NOT EXISTS.
-- Единиците за измерване са в името на колоната (_kg, _m, _s).

CREATE TABLE IF NOT EXISTS users (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    username      VARCHAR(50)  NOT NULL UNIQUE,
    password_hash CHAR(60)     NOT NULL,
    role          ENUM('USER', 'ADMIN') NOT NULL DEFAULT 'USER',
    created_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS engines (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    name     VARCHAR(100) NOT NULL UNIQUE,
    thrust_n DOUBLE       NOT NULL,
    isp_s    DOUBLE       NOT NULL,
    mass_kg  DOUBLE       NOT NULL
);

CREATE TABLE IF NOT EXISTS rockets (
    id              INT AUTO_INCREMENT PRIMARY KEY,
    user_id         INT          NOT NULL,
    name            VARCHAR(100) NOT NULL,
    payload_mass_kg DOUBLE       NOT NULL,
    created_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS stages (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    rocket_id    INT    NOT NULL,
    engine_id    INT    NOT NULL,
    stage_order  INT    NOT NULL,
    dry_mass_kg  DOUBLE NOT NULL,
    fuel_mass_kg DOUBLE NOT NULL,
    FOREIGN KEY (rocket_id) REFERENCES rockets (id) ON DELETE CASCADE,
    FOREIGN KEY (engine_id) REFERENCES engines (id),
    UNIQUE (rocket_id, stage_order),
    CHECK (stage_order BETWEEN 1 AND 3)
);

CREATE TABLE IF NOT EXISTS simulations (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    rocket_id        INT      NOT NULL,
    launch_angle_deg DOUBLE   NOT NULL,
    time_step_s      DOUBLE   NOT NULL,
    status           ENUM('QUEUED', 'RUNNING', 'DONE', 'FAILED') NOT NULL DEFAULT 'QUEUED',
    max_altitude_m   DOUBLE,
    max_velocity_ms  DOUBLE,
    reached_orbit    BOOLEAN,
    created_at       DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (rocket_id) REFERENCES rockets (id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS telemetry_points (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    simulation_id    INT    NOT NULL,
    t_s              DOUBLE NOT NULL,
    altitude_m       DOUBLE NOT NULL,
    velocity_ms      DOUBLE NOT NULL,
    acceleration_ms2 DOUBLE NOT NULL,
    mass_kg          DOUBLE NOT NULL,
    FOREIGN KEY (simulation_id) REFERENCES simulations (id) ON DELETE CASCADE
);
