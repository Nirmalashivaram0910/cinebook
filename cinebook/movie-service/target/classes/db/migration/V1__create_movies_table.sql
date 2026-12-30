CREATE TABLE movies (
    movie_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    title VARCHAR(150) NOT NULL,
    description VARCHAR(2000),

    duration_minutes SMALLINT NOT NULL,
    language VARCHAR(50) NOT NULL,
    genres TEXT[] NOT NULL DEFAULT '{}',

    certification VARCHAR(20),
    release_date DATE,

    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_movies_title
        CHECK (length(trim(title)) > 0),

    CONSTRAINT chk_movies_duration
        CHECK (duration_minutes BETWEEN 1 AND 600),

    CONSTRAINT chk_movies_genres
        CHECK (cardinality(genres) >= 1),

    CONSTRAINT chk_movies_status
        CHECK (status IN ('ACTIVE', 'INACTIVE', 'ARCHIVED'))
);