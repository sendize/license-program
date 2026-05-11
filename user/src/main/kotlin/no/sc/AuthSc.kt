package no.sc

import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.context.annotation.Lazy
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class AuthSc(
    private val jdbcTemplate: JdbcTemplate,
    private val passwordEncoder: PasswordEncoder,
    @Lazy private val authenticationManager: AuthenticationManager,
) : UserDetailsService {

    fun isAuthenticated(): Boolean {
        val auth = SecurityContextHolder.getContext().authentication
        return auth?.isAuthenticated == true && !auth.name.equals("anonymousUser")
    }

    fun register(email: String, password: String): Boolean {
        val exists = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM user_account WHERE email = LOWER(?)",
            Int::class.java,
            email
        ) ?: 0

        if (exists > 0) return false

        val hashed = passwordEncoder.encode(password)
        jdbcTemplate.update(
            "INSERT INTO user_account (email, password, verified, country_code) VALUES (LOWER(?), ?, FALSE, 'NO')",
            email, hashed
        )

        val authentication = UsernamePasswordAuthenticationToken(email, password)
        val result = authenticationManager.authenticate(authentication)
        val context = SecurityContextHolder.getContext()
        context.authentication = result
        return true
    }

    override fun loadUserByUsername(email: String): UserDetails {
        val user = jdbcTemplate.queryForObject(
            "SELECT email, password FROM user_account WHERE email = LOWER(?)",
            { rs, _ ->
                rs.getString("email") to rs.getString("password")
            },
            email
        ) ?: throw UsernameNotFoundException("User not found: $email")

        return User.builder()
            .username(user.first)
            .password(user.second)
            .build()
    }
}
