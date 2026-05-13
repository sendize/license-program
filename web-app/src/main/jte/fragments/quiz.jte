@import java.time.LocalDateTime
@import java.time.format.DateTimeFormatter
@param java.util.List<java.util.Map<String, Object>> quizResults
<div>
    <h2>Quiz</h2>
    <p style="margin-top:1rem;color:#666;">Your quiz results will appear here.</p>
    @if(quizResults != null && !quizResults.isEmpty())
    <table style="width:100%;border-collapse:collapse;margin-top:1rem;">
        <thead>
            <tr style="text-align:left;border-bottom:2px solid #ddd;">
                <th style="padding:0.5rem;">Quiz Type</th>
                <th style="padding:0.5rem;">Question #</th>
                <th style="padding:0.5rem;">Correct</th>
                <th style="padding:0.5rem;">Date</th>
            </tr>
        </thead>
        <tbody>
            @for(java.util.Map<String, Object> result : quizResults)
            <tr style="border-bottom:1px solid #eee;">
                <td style="padding:0.5rem;">${String.valueOf(result.get("quizType"))}</td>
                <td style="padding:0.5rem;">${String.valueOf(result.get("questionId"))}</td>
                <td style="padding:0.5rem;">${String.valueOf(result.get("correct"))}</td>
                <td style="padding:0.5rem;">${String.valueOf(result.get("createdAt"))}</td>
            </tr>
            @endfor
        </tbody>
    </table>
    @endif
</div>
