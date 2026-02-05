<!doctype html>
<html>
<head>
    <title>Login</title>
</head>
<body>

<h2>Sign In</h2>

<g:if test="${flash.message}">
    <p style="color:red">${flash.message}</p>
</g:if>

<form method="post" action="/login/authenticate">
    <label>Username</label><br>
    <input name="username"/><br>

    <label>Password</label><br>
    <input type="password" name="password"/><br><br>

    <button type="submit">Login</button>
</form>

</body>
</html>
