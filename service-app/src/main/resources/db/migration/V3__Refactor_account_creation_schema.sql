-- Drop legacy tables
DROP TABLE IF EXISTS kyc_verifications;
DROP TABLE IF EXISTS exchange_accounts;
DROP TABLE IF EXISTS account_creation_requests;

-- Create the orchestrator tracking table
CREATE TABLE IF NOT EXISTS account_creation_data (
    id BIGSERIAL PRIMARY KEY,
    profile_id VARCHAR(255) NOT NULL,
    status VARCHAR(50) NOT NULL,
    attempt_count INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_account_creation_data_profile_status ON account_creation_data(profile_id, status);

-- Create the audit trail table
CREATE TABLE IF NOT EXISTS account_audit_data (
    id BIGSERIAL PRIMARY KEY,
    account_creation_id BIGINT NOT NULL REFERENCES account_creation_data(id),
    exchange VARCHAR(50) NOT NULL,
    segment_name VARCHAR(50) NOT NULL,
    status VARCHAR(50) NOT NULL,
    message TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_account_audit_data_creation_id ON account_audit_data(account_creation_id);
