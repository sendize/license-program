package sc

import tools.jackson.dataformat.yaml.YAMLMapper
import tools.jackson.module.kotlin.readValue
import jakarta.annotation.PostConstruct
import org.springframework.stereotype.Service
import mdl.Answer
import mdl.Question
import mdl.QuizType
import net.openhft.hashing.LongHashFunction
import java.util.concurrent.ConcurrentHashMap

@Service
class QuizSc {
    private val yamlMapper = YAMLMapper()
    private val quizDataCache = ConcurrentHashMap<QuizType, MutableList<Question>>()

    @PostConstruct
    fun preloadOnStartup() {
        for (quizType in QuizType.entries) {
            synchronized(quizDataCache) {
                val resourcePath = "quiz_data/${quizType.name.lowercase()}.yaml"
                val inputStream = javaClass.classLoader.getResourceAsStream(resourcePath)
                    ?: continue

                val rawList = yamlMapper.readValue<List<Map<String, Any?>>>(inputStream)
                val questions = rawList.mapIndexed { index, raw ->
                    val answers = (raw["qas"] as? List<Map<String, Any?>>)?.map { ans ->
                        Answer(
                            qa = ans["qa"] as? String,
                            qa_en = ans["qa_en"] as? String,
                            qa_a = ans["qa_a"] as? String,
                            ic = (ans["ic"] as? Boolean) ?: false
                        )
                    } ?: emptyList()

                    val questionText = raw["q"] as String
                    val hashedId = LongHashFunction.xx(0).hashChars(questionText).toString(16)

                    Question(
                        id = "${quizType.name.lowercase()}_q$index",
                        hashedId = hashedId,
                        q = questionText,
                        q_en = raw["q_en"] as? String,
                        e = raw["e"] as? String,
                        e_en = raw["e_en"] as? String,
                        qas = answers,
                        ip = raw["ip"] as? String
                    )
                }.toMutableList()

                quizDataCache[quizType] = questions
                println("Loaded ${questions.size} questions for ${quizType.name}")
            }
        }
    }
}
