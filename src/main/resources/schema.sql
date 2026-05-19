DROP TABLE IF EXISTS runs;

CREATE TABLE runs (
    run_id UUID PRIMARY KEY,
    game_name VARCHAR(80) NOT NULL,
    description VARCHAR(255),
    difficulty VARCHAR(20) NOT NULL,
    defeated_cannot_return_to_team BOOLEAN NOT NULL,
    started_date DATE,
    finished_date DATE
);