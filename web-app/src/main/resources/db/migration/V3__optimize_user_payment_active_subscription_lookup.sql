CREATE INDEX IF NOT EXISTS idx_user_payment_user_id_date_end_desc
    ON user_payment (user_id, date_end DESC)
    INCLUDE (created_at)
    WHERE date_end IS NOT NULL;
