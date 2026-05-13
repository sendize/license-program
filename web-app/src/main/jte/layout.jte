@import org.springframework.security.core.context.SecurityContextHolder
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>App</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: system-ui, -apple-system, sans-serif; }
        .top-nav { background: #1a1a2e; color: white; padding: 1rem 2rem; display: flex; justify-content: space-between; align-items: center; }
        .top-nav a { color: white; text-decoration: none; margin-left: 1.5rem; }
        .top-nav a:hover { text-decoration: underline; }
        .layout { display: flex; min-height: calc(100vh - 56px); }
        .left-nav { width: 220px; background: #f0f0f5; padding: 1rem; border-right: 1px solid #ddd; flex-shrink: 0; }
        .left-nav a { display: block; padding: 0.6rem 0.8rem; color: #333; text-decoration: none; border-radius: 6px; margin-bottom: 0.25rem; }
        .left-nav a:hover, .left-nav a.active { background: #ddd; }
        .content { flex: 1; padding: 2rem; }
    </style>
</head>
<body>
    @template.fragments.topNav(authentication = SecurityContextHolder.getContext() != null ? SecurityContextHolder.getContext().getAuthentication() : null)
    <div class="layout">
        @template.fragments.leftNav()
        <div class="content">
            @template.fragments.quiz(quizResults = null)
        </div>
    </div>
</body>
</html>
