<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<h1 th:text="${welcomeMessage}">Buradaki yazı tarayıcıda değişecek</h1>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Spring Blog Platform</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

    <header>
        <div class="container">
            <a href="#" class="logo">Spring<span>Blog</span></a>
            <nav>
                <ul>
                    <li><a href="#">Home</a></li>
                    <li><a href="#">Articles</a></li>
                    <li><a href="#">About</a></li>
                </ul>
            </nav>
        </div>
    </header>

    <section class="hero">
        <div class="container">
            <h1>${welcomeMessage}</h1>
            <p>Welcome to the early stage of my university project. This platform will be a modern Content Management System built with Spring Boot and FreeMarker.</p>
            <a href="#" class="btn">Explore Project Details</a>
        </div>
    </section>

    <section class="details">
        <div class="container">
            <h2>Current Project Status (Fake Data)</h2>
            <div class="grid">
                <div class="card">
                    <h3>Project Type</h3>
                    <p><strong>${projectType}</strong></p>
                    <small>A fully dynamic Content Management System.</small>
                </div>

                <div class="card">
                    <h3>Tech Stack</h3>
                    <p>Spring Boot, Java 21, FreeMarker (FTLH), Maven</p>
                </div>

                <div class="card">
                    <h3>Repository</h3>
                    <p>GitHub Repository Created.</p>
                    <small>Lector added as collaborator.</small>
                </div>
            </div>
        </div>
    </section>

    <footer>
        <div class="container">
            <p>&copy; 2023 [Your Name] - University Project Platform.</p>
        </div>
    </footer>

</body>
</html>