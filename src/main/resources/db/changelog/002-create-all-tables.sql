-- USERS Table :
CREATE TABLE customers(
    id BIGSERIAL PRIMARY KEY,
    user_id VARCHAR(100) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    age INTEGER NOT NULL,
    gender VARCHAR(25),
    city VARCHAR(100),
    country VARCHAR(100) DEFAULT 'India',
    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    created_by BIGINT,
    updated_by BIGINT
);

-- LOAN Table :
CREATE TABLE loan_application(
    id BIGSERIAL PRIMARY KEY,
    application_id VARCHAR(100) NOT NULL UNIQUE,

    customer_id BIGINT NOT NULL, -- fk

    product_code product_code,  -- enum
    requested_amount NUMERIC(14,2) NOT NULL,
    approved_amount NUMERIC(14,2),
    terms_month INT,
    interest_rate_percent NUMERIC(5,2),

    loan_application_status loan_application_status NOT NULL DEFAULT 'DRAFT', -- FIXED

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    created_by BIGINT,
    updated_by BIGINT,

    FOREIGN KEY(customer_id) REFERENCES customers(id)
);

-- EMI schedule
CREATE TABLE emi_schedule(
    id BIGSERIAL PRIMARY KEY,
    emi_id VARCHAR(100) NOT NULL UNIQUE,

    application_id BIGINT NOT NULL,  -- FK

    installment_number INT NOT NULL,
    due_date TIMESTAMPTZ NOT NULL,
    principal_due NUMERIC(14,2) NOT NULL,
    interest_due NUMERIC(14,2) NOT NULL,
    fees_due NUMERIC(14,2) DEFAULT 0,
    total_amount NUMERIC(14,2) NOT NULL,

    status emi_status NOT NULL DEFAULT 'PENDING',

    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW(),

    FOREIGN KEY(application_id) REFERENCES loan_application(id)
);

-- EMI Payments
CREATE TABLE emi_payment(
    id BIGSERIAL PRIMARY KEY,
    emi_payment_id VARCHAR(100) NOT NULL,

    emi_id BIGINT NOT NULL,  -- fk

    amount NUMERIC(14,2) NOT NULL,
    payment_method payment_method,
    payment_status payment_status NOT NULL DEFAULT 'PENDING',
    payment_timestamp TIMESTAMPTZ DEFAULT NOW(),
    is_late BOOLEAN DEFAULT FALSE,

    created_at TIMESTAMPTZ DEFAULT NOW(),
    updated_at TIMESTAMPTZ DEFAULT NOW(),

    FOREIGN KEY(emi_id) REFERENCES emi_schedule(id)
);

-- proof files
CREATE TABLE payment_proofs(
    id BIGSERIAL PRIMARY KEY,

    payment_id BIGINT NOT NULL, -- fk FIXED TYPE

    file_path TEXT NOT NULL,
    file_name VARCHAR(255),
    content_type VARCHAR(100),
    file_size BIGINT,

    uploaded_at TIMESTAMPTZ DEFAULT NOW(),

    FOREIGN KEY(payment_id) REFERENCES emi_payment(id) -- FIXED TABLE NAME
);
