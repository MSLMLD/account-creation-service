-- Drop onboarding_step column from account_creation_requests
ALTER TABLE account_creation_requests DROP COLUMN IF EXISTS onboarding_step;
