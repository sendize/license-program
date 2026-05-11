ALTER TABLE quiz_results
    ALTER COLUMN question_id TYPE INTEGER
    USING question_id::integer;
