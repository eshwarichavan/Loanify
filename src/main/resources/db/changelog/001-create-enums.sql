-- Loan application status enum
CREATE TYPE loan_application_status AS ENUM (
    'DRAFT',
    'SUBMITTED',
    'UNDER_REVIEW',
    'APPROVED',
    'REJECTED',
    'WITHDRAWN'
);


-- Product code
CREATE TYPE product_code AS ENUM(
    'PERSONAL',
    'HOME',
    'AUTO',
    'EDUCATION',
    'TRAVEL'

);

-- EMI status enum
CREATE TYPE emi_status AS ENUM (
    'PENDING',
    'PARTIALLY_PAID',
    'PAID',
    'DEFAULTED',
    'CANCELLED'
);

-- Payment status enum
CREATE TYPE payment_status AS ENUM (
    'PENDING',
    'COMPLETED',
    'FAILED',
    'REVERSED'
);

-- Payment method enum
CREATE TYPE payment_method AS ENUM (
    'BANK_TRANSFER',
    'NEFT',
    'RTGS',
    'UPI',
    'CARD',
    'CASH',
    'OTHER'
);



