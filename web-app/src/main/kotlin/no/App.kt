package no


import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.scheduling.annotation.EnableAsync
import org.springframework.scheduling.annotation.EnableScheduling
import org.springframework.session.jdbc.config.annotation.web.http.EnableJdbcHttpSession

@SpringBootApplication
@EnableJdbcHttpSession(maxInactiveIntervalInSeconds = 15 * 60)
@EnableScheduling
@EnableAsync
class LicenseProgram

fun main(args: Array<String>) {
    runApplication<LicenseProgram>(*args)
}