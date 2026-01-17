-- Bank Directory Table
-- Stores mapping between country + bank code and BIC
CREATE TABLE IF NOT EXISTS bank_directory (
    id BIGSERIAL PRIMARY KEY,
    country VARCHAR(2) NOT NULL,
    bank_code VARCHAR(20) NOT NULL,
    bic VARCHAR(11) NOT NULL,
    bank_name VARCHAR(255),
    CONSTRAINT uk_bank_directory_country_bank_code UNIQUE (country, bank_code)
);

-- TIPS Directory Table
-- Stores TIPS network participants and their reachability status
CREATE TABLE IF NOT EXISTS tips_directory (
    id BIGSERIAL PRIMARY KEY,
    bic VARCHAR(11) NOT NULL UNIQUE,
    participant_type VARCHAR(50),
    reachable BOOLEAN NOT NULL DEFAULT false,
    valid_from DATE,
    valid_to DATE,
    participant_name VARCHAR(255)
);

-- Indexes for faster lookups
CREATE INDEX IF NOT EXISTS idx_bank_directory_country_bank_code
    ON bank_directory(country, bank_code);

CREATE INDEX IF NOT EXISTS idx_tips_directory_bic
    ON tips_directory(bic);

CREATE INDEX IF NOT EXISTS idx_tips_directory_bic_validity
    ON tips_directory(bic, valid_from, valid_to);
