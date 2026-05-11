DROP TABLE IF EXISTS referral_record;

DROP INDEX IF EXISTS uq_user_account_referral_code;

ALTER TABLE user_account
    DROP CONSTRAINT IF EXISTS ck_user_account_referral_discount_percent,
    DROP COLUMN IF EXISTS referral_code,
    DROP COLUMN IF EXISTS referral_discount_percent;
