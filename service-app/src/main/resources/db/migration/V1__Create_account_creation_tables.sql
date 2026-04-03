-- Create account_creation_requests table
CREATE TABLE IF NOT EXISTS account_creation_requests (
    id BIGSERIAL PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    profile_id VARCHAR(255) NOT NULL,
    exchange VARCHAR(50) NOT NULL,
    user_data JSONB,
    onboarding_step VARCHAR(50) NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    account_id VARCHAR(255),
    exchange_account_id VARCHAR(255),
    error_message TEXT,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    processed_at TIMESTAMP WITH TIME ZONE
);

-- Create indexes for account_creation_requests
CREATE INDEX IF NOT EXISTS idx_account_creation_requests_profile_id ON account_creation_requests(profile_id);
CREATE INDEX IF NOT EXISTS idx_account_creation_requests_exchange ON account_creation_requests(exchange);
CREATE INDEX IF NOT EXISTS idx_account_creation_requests_status ON account_creation_requests(status);
CREATE INDEX IF NOT EXISTS idx_account_creation_requests_created_at ON account_creation_requests(created_at);

-- Create exchange_accounts table for tracking exchange-specific accounts
CREATE TABLE IF NOT EXISTS exchange_accounts (
    id BIGSERIAL PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    profile_id VARCHAR(255) NOT NULL,
    exchange VARCHAR(50) NOT NULL,
    exchange_account_id VARCHAR(255) NOT NULL,
    demat_account_number VARCHAR(255),
    pan_card VARCHAR(10),
    bse_mf_code VARCHAR(10),
    client_code VARCHAR(20),
    dp_id VARCHAR(10),
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    verification_status VARCHAR(50),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Create indexes for exchange_accounts
CREATE INDEX IF NOT EXISTS idx_exchange_accounts_profile_id ON exchange_accounts(profile_id);
CREATE INDEX IF NOT EXISTS idx_exchange_accounts_exchange ON exchange_accounts(exchange);
CREATE INDEX IF NOT EXISTS idx_exchange_accounts_status ON exchange_accounts(status);
CREATE INDEX IF NOT EXISTS idx_exchange_accounts_exchange_account_id ON exchange_accounts(exchange_account_id);

-- Create kyc_verifications table
CREATE TABLE IF NOT EXISTS kyc_verifications (
    id BIGSERIAL PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    profile_id VARCHAR(255) NOT NULL,
    pan_card VARCHAR(10) NOT NULL,
    aadhaar_number VARCHAR(12) NOT NULL,
    pan_document_url VARCHAR(500),
    aadhaar_document_url VARCHAR(500),
    verification_status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    cvl_reference_id VARCHAR(100),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    verified_at TIMESTAMP WITH TIME ZONE
);

-- Create indexes for kyc_verifications
CREATE INDEX IF NOT EXISTS idx_kyc_verifications_profile_id ON kyc_verifications(profile_id);
CREATE INDEX IF NOT EXISTS idx_kyc_verifications_pan_card ON kyc_verifications(pan_card);
CREATE INDEX IF NOT EXISTS idx_kyc_verifications_status ON kyc_verifications(verification_status);
CREATE INDEX IF NOT EXISTS idx_kyc_verifications_created_at ON kyc_verifications(created_at);
