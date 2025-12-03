ALTER TABLE emi_schedule
ADD COLUMN outstanding_amount NUMERIC(14,2);


ALTER TABLE loan_application
ADD COLUMN approved_at TIMESTAMPTZ;
