-- Never edit this file once it has run. Add V2__..., V3__... for later changes.

CREATE TABLE users (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    username      VARCHAR(30)  NOT NULL,
    password_hash VARCHAR(100) NOT NULL,
    created_at    DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
    PRIMARY KEY (id),
    CONSTRAINT uk_users_username UNIQUE (username)
);

CREATE TABLE matches (
    id          BIGINT      NOT NULL AUTO_INCREMENT,
    player_a_id BIGINT      NOT NULL,
    player_b_id BIGINT      NOT NULL,
    status      VARCHAR(20) NOT NULL,
    score_a     INT         NOT NULL DEFAULT 0,
    score_b     INT         NOT NULL DEFAULT 0,
    created_at  DATETIME(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
    finished_at DATETIME(3) NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_matches_player_a FOREIGN KEY (player_a_id) REFERENCES users (id),
    CONSTRAINT fk_matches_player_b FOREIGN KEY (player_b_id) REFERENCES users (id)
);

-- One row is one kick: one player shoots and the other dives.
-- A zone is NULL when that player did not choose in time.
CREATE TABLE rounds (
    id           BIGINT      NOT NULL AUTO_INCREMENT,
    match_id     BIGINT      NOT NULL,
    round_number INT         NOT NULL,
    shooter_id   BIGINT      NOT NULL,
    shot_zone    VARCHAR(20) NULL,
    dive_zone    VARCHAR(20) NULL,
    goal         BOOLEAN     NOT NULL,
    resolved_at  DATETIME(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
    PRIMARY KEY (id),
    CONSTRAINT fk_rounds_match FOREIGN KEY (match_id) REFERENCES matches (id),
    CONSTRAINT fk_rounds_shooter FOREIGN KEY (shooter_id) REFERENCES users (id),
    -- The safety net: two servers can never both record the same round.
    CONSTRAINT uk_rounds_match_round UNIQUE (match_id, round_number)
);
