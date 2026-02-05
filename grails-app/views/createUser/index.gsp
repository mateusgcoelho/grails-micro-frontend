<!doctype html>
<html>
<head>
    <title>Create User</title>
</head>
<body>

<h2>Create User</h2>

<g:if test="${flash.message}">
    <p style="color:red">${flash.message}</p>
</g:if>

<form method="post" action="/createUser/save">
    <label>Username</label><br>
    <input name="username"/><br>

    <label>Password</label><br>
    <input type="password" name="password"/><br><br>

    <button type="submit">Create User</button>
</form>

</body>
</html>
