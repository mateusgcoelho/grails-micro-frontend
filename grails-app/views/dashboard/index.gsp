<%@ page contentType="text/html;charset=UTF-8" %>

<head>
    <title>Dashboard</title>
    <link rel="stylesheet" href="${resource(dir:'stylesheets', file:'dashboard.css')}" />
</head>

<main>
    <nav>
        <h1>Dashboard</h1>

        <div>
            <a href="/dashboard">Dashboard</a>

            <a href="/login/logout">Logout</a>
        </div>
    </nav>

    <iframe
        id="react-microfrontend-host"
        src="http://localhost:5000"
        title="React Microfrontend"
    ></iframe>
</main>
