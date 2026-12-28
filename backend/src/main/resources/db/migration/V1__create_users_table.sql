-- ==========================================
-- StreamPOS
-- Migration V1: Create Users Table
-- ==========================================

CREATE TABLE streampos.users (

    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    full_name VARCHAR(150) NOT NULL,

    username VARCHAR(100) NOT NULL,

    email VARCHAR(255) NOT NULL,

    password_hash VARCHAR(255) NOT NULL,

    role VARCHAR(20) NOT NULL,

    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    created_by UUID REFERENCES streampos.users(id),

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_users_role
        CHECK (role IN ('OWNER', 'MANAGER', 'CASHIER')),

    CONSTRAINT chk_users_username
        CHECK (username NOT LIKE '%@%')

);

-- Prevent duplicate usernames
CREATE UNIQUE INDEX uq_users_username
    ON streampos.users (LOWER(username));

-- Prevent duplicate email addresses
CREATE UNIQUE INDEX uq_users_email
    ON streampos.users (LOWER(email));

-- Improve role-based queries
CREATE INDEX idx_users_role
    ON streampos.users (role);

-- Restrict public schema access
REVOKE ALL ON SCHEMA streampos FROM PUBLIC;