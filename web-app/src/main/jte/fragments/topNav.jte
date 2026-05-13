@import org.springframework.security.core.context.SecurityContextHolder
@import org.springframework.security.core.Authentication
@param Authentication authentication
<nav class="top-nav">
    <div>
        <strong>License Program</strong>
    </div>
    <div>
        @if(authentication != null && authentication.isAuthenticated())
        <span>Hello, ${authentication.getName()}</span>
        <form style="display:inline" action="/logout" method="post">
            <button type="submit" style="background:none;border:none;color:white;cursor:pointer;text-decoration:underline;">Logout</button>
        </form>
        @else
        <a href="/login">Login</a>
        @endif
    </div>
</nav>
