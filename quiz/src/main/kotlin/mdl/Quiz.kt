package mdl

data class Answer(
    val qa: String?,
    val qa_en: String?,
    val qa_a: String? = null,
    val ic: Boolean = false
)


data class Question(
    val id: String,
    val hashedId: String,
    val q: String,
    val q_en: String?,
    val e: String?,
    val e_en: String?,
    val qas: List<Answer>,
    val ip: String?,
)