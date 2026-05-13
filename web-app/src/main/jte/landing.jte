<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Welcome</title>
</head>

<body>
    <h1>Welcome</h1>
    <p>Sign up to get started.</p>
    <form method="post" action="/signup">
        <label for="email" style="color: red"s>Email</label>
        <input type="email" id="email" name="email" required autofocus />
        <label for="password">Password</label>
        <input type="password" id="password" name="password" required />
        <button type="submit">Sign up</button>
    </form>
    <p>Already have an account? <a href="/login">Log in</a></p>
</body>
</html>
