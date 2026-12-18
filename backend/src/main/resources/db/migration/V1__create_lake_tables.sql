CREATE TABLE lake(
    id  BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name TEXT unique NOT NULL,
    latitude NUMERIC(9, 6) NOT NULL ,
    longitude NUMERIC(9, 6) NOT NULL ,
    usgs_id TEXT unique NOT NULL ,
    normal_level NUMERIC(7, 2) NOT NULL
);

CREATE TABLE water_level_reading(
    id  BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    measured_at TIMESTAMPTZ NOT NULL,
    lake_id BIGINT NOT NULL,
    value NUMERIC(7,2) NOT NULL,
    foreign key (lake_id) references lake(id),
    UNIQUE (lake_id, measured_at)
);