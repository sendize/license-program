CREATE INDEX IF NOT EXISTS idx_quiz_results_user_quiz_question_correct
    ON quiz_results (user_id, quiz_type, question_id)
    INCLUDE (correct);
