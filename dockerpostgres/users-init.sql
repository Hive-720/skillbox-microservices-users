CREATE SCHEMA users_scheme;

CREATE TABLE users_scheme.cities
(
    id      BIGINT PRIMARY KEY,
    uuid    VARCHAR(50)  NOT NULL UNIQUE,
    name    VARCHAR(256) NOT NULL,
    region  VARCHAR(256),
    country VARCHAR(256) NOT NULL
);

CREATE TABLE users_scheme.users
(
    id          BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    uuid        VARCHAR(50)  NOT NULL UNIQUE,
    first_name  VARCHAR(256) NOT NULL,
    last_name   VARCHAR(256) NOT NULL,
    middle_name VARCHAR(256),
    nick_name   VARCHAR(256),
    msisdn      VARCHAR(50) UNIQUE,
    login       VARCHAR(256) NOT NULL UNIQUE,
    email       VARCHAR(320) NOT NULL UNIQUE,
    avatar_name VARCHAR(2000),
    city_id     BIGINT,
    about       VARCHAR(1000),
    status      INTEGER      NOT NULL,
    sex         INTEGER      NOT NULL,
    created_at  TIMESTAMP    NOT NULL,
    birthday_at TIMESTAMP,
    deleted_at  TIMESTAMP
);

CREATE INDEX users_uuid_idx ON users_scheme.users (uuid);
CREATE INDEX users_login_idx ON users_scheme.users (login);
CREATE INDEX user_name_tsv_index ON users_scheme.users
    USING GIN ((to_tsvector('simple', first_name) || to_tsvector('simple', last_name)));

CREATE TABLE users_scheme.user_skills
(
    id      BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    uuid    VARCHAR(50) UNIQUE NOT NULL,
    name    VARCHAR(256)       NOT NULL,
    level   INTEGER,
    user_id BIGINT             NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users_scheme.users (id)
);

CREATE TABLE users_scheme.subscriptions
(
    id         BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    user_id    BIGINT NOT NULL REFERENCES users_scheme.users (id),
    to_user_id BIGINT NOT NULL REFERENCES users_scheme.users (id)
);

CREATE INDEX subscription_user_id_idx ON users_scheme.subscriptions (user_id);
CREATE INDEX subscription_to_user_id_idx ON users_scheme.subscriptions (to_user_id);