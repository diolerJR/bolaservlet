<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Bola 8 Mágica</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
    <div class="container">
        <h1>🎱 Bola 8 Mágica (Servlet)</h1>
        <p class="subtitle">Realiza una pregunta de sí o no y descubre tu destino</p>

        <div class="ball <%= request.getAttribute("respuesta") != null ? "shake" : "" %>">
            <div class="answer-window">
                <% 
                if (request.getAttribute("respuesta") != null) {
                    String respuesta = (String) request.getAttribute("respuesta");
                %>
                    <div class="answer-text"><%= respuesta %></div>
                <% 
                } 
                %>
            </div>
        </div>

        <form method="POST" action="<%= request.getContextPath() %>/bola">
            <div class="input-group">
                <input 
                    type="text" 
                    id="pregunta"
                    name="pregunta" 
                    placeholder="Escribe tu pregunta aquí..." 
                    required
                >
            </div>
            <button type="submit">Consultar a la Bola</button>
        </form>

        <p class="author">Jorge Garre </p>

    </div>
</body>
</html>
