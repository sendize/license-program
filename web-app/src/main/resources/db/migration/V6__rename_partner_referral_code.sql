ALTER TABLE partner_attribution
    RENAME COLUMN referral_code TO partner_code;

ALTER TABLE partner_attribution
    RENAME CONSTRAINT ck_partner_attribution_referral_code_not_blank TO ck_partner_attribution_partner_code_not_blank;

ALTER TABLE partner_attribution
    RENAME CONSTRAINT ck_partner_attribution_referral_code_lowercase TO ck_partner_attribution_partner_code_lowercase;

ALTER TABLE partner_attribution
    RENAME CONSTRAINT ck_partner_attribution_referral_code_format TO ck_partner_attribution_partner_code_format;
