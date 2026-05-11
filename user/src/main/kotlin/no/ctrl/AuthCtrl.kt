package no.ctrl

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam
import no.sc.AuthSc

@Controller
class AuthCtrl(
    private val authSc: AuthSc,
) {
    @GetMapping("/login")
    fun loginPage(): String = "login"

    @GetMapping("/signup")
    fun signupPage(): String = "signup"

    @PostMapping("/signup")
    fun signup(@RequestParam email: String, @RequestParam password: String): String {
        return if (authSc.register(email, password)) "redirect:/app" else "redirect:/signup?error=emailTaken"
    }

    @GetMapping("/forgot-password")
    fun forgotPasswordPage(): String = "forgot-password"

    @GetMapping("/reset-password")
    fun resetPasswordPage(): String = "reset-password"

    @GetMapping("/verify")
    fun verifyPage(): String = "verify"
}
