-- Store codes: SWZ-1001, SWZ-1002, ... never reused
CREATE SEQUENCE store_code_seq START WITH 1001;

CREATE TABLE stores (
                        id            UUID         PRIMARY KEY DEFAULT gen_random_uuid(),
                        code          VARCHAR(20)  NOT NULL UNIQUE DEFAULT ('SWZ-' || nextval('store_code_seq')),
                        name          VARCHAR(80)  NOT NULL,
                        owner_name    VARCHAR(100) NOT NULL,
                        email         VARCHAR(150) NOT NULL,
                        phone         VARCHAR(10)  NOT NULL UNIQUE,
                        gst_number    VARCHAR(15)  UNIQUE,
                        status        VARCHAR(20)  NOT NULL DEFAULT 'pending'
                            CHECK (status IN ('pending', 'active', 'suspended', 'rejected')),
                        status_reason TEXT,
                        created_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
                        updated_at    TIMESTAMPTZ  NOT NULL DEFAULT now()
);