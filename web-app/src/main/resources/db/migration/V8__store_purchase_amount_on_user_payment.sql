ALTER TABLE user_payment
    ADD COLUMN purchase_amount_minor INTEGER,
    ADD COLUMN purchase_currency CHAR(3);

ALTER TABLE user_payment
    ADD CONSTRAINT ck_user_payment_purchase_amount_non_negative
        CHECK (purchase_amount_minor IS NULL OR purchase_amount_minor >= 0),
    ADD CONSTRAINT ck_user_payment_purchase_currency_format
        CHECK (
            purchase_currency IS NULL
            OR (
                purchase_currency = upper(purchase_currency)
                AND purchase_currency ~ '^[A-Z]{3}$'
            )
        );
