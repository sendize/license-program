package no.ctrl

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import no.sc.AuthSc

@Controller
class HomeCtrl(
    private val authSc: AuthSc
) {

    @GetMapping("/")
    fun rootRedirect(): String {
        val isAuthenticated = authSc.isAuthenticated()
        return if(isAuthenticated) {
            "redirect:/app"
        }else{
            "landing"
        }

    }

    @GetMapping("/app")
    fun app(): String {
        val isAuthenticated = authSc.isAuthenticated()
        return if(isAuthenticated) {
            "layout.html"
        }else{
            "redirect:/"
        }
    }
}