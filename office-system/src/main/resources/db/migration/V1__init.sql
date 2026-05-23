

CREATE TABLE IF NOT EXISTS app_users (
    id         BIGSERIAL PRIMARY KEY,
    username   VARCHAR(100) NOT NULL UNIQUE,
    password   VARCHAR(255) NOT NULL,
    role       VARCHAR(50)  NOT NULL DEFAULT 'ROLE_USER',
    created_at TIMESTAMP    NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS workers (
    id       BIGSERIAL PRIMARY KEY,
    name     VARCHAR(255) NOT NULL,
    position VARCHAR(100) NOT NULL,
    salary   NUMERIC(12,2) NOT NULL DEFAULT 0,
    bonus    NUMERIC(12,2) NOT NULL DEFAULT 0,
    type     VARCHAR(50)  NOT NULL  
);

CREATE TABLE IF NOT EXISTS documents (
    id         BIGSERIAL PRIMARY KEY,
    title      VARCHAR(255) NOT NULL,
    author     VARCHAR(255) NOT NULL,
    created_at DATE         NOT NULL DEFAULT CURRENT_DATE,
    type       VARCHAR(50)  NOT NULL, 
    pages      INTEGER,                
    amount     NUMERIC(14,2)           --
);

CREATE TABLE IF NOT EXISTS meetings (
    id       BIGSERIAL PRIMARY KEY,
    title    VARCHAR(255) NOT NULL,
    date     DATE         NOT NULL,
    location VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS meeting_participants (
    meeting_id BIGINT NOT NULL REFERENCES meetings(id) ON DELETE CASCADE,
    worker_id  BIGINT NOT NULL REFERENCES workers(id)  ON DELETE CASCADE,
    role       VARCHAR(100),
    PRIMARY KEY (meeting_id, worker_id)
);


INSERT INTO app_users (username, password, role)
VALUES ('admin', '$2a$12$pzFiGXq6HJV6C5dBl3jFTuXN.MjHVrw.9JYlmzENBqCpzH3Y2eT8C', 'ROLE_ADMIN')
ON CONFLICT (username) DO NOTHING;
