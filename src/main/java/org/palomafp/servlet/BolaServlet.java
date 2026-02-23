package org.palomafp.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Random;

/**
 * Servlet que implementa la lógica de la Bola 8 Mágica
 * Recibe una pregunta, selecciona una respuesta aleatoria y redirige a index.jsp
 */
@WebServlet(urlPatterns = "/bola", name = "BolaServlet")
public class BolaServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    
    // Array de posibles respuestas de la Bola 8 Mágica
    private static final String[] RESPUESTAS = {
        // Positivas
        "Es cierto",
        "Definitivamente sí",
        "Sin duda",
        "Sí, definitivamente",
        "Puedes confiar en ello",
        "Como yo lo veo, sí",
        "Muy probable",
        "Perspectiva buena",
        "Sí",
        "Las señales apuntan a que sí",
        
        // No comprometidas
        "Respuesta confusa, intenta de nuevo",
        "Pregunta de nuevo más tarde",
        "Mejor no decirte ahora",
        "No puedo predecirlo ahora",
        "Concéntrate y pregunta de nuevo",
        
        // Negativas
        "No cuentes con ello",
        "Mi respuesta es no",
        "Mis fuentes dicen que no",
        "Las perspectivas no son tan buenas",
        "Muy dudoso"
    };
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Establecer encoding UTF-8 en la respuesta
        response.setContentType("text/html; charset=UTF-8");
        
        // Obtener la pregunta del formulario
        String pregunta = request.getParameter("pregunta");
        
        // Validar que la pregunta no esté vacía
        if (pregunta == null) pregunta = "";

        // Seleccionar una respuesta aleatoria
        Random random = new Random();
        int indice = random.nextInt(RESPUESTAS.length);
        String respuesta = RESPUESTAS[indice];
        
        // Guardar la respuesta en la sesión o atributo de request
        request.setAttribute("respuesta", respuesta);
        request.setAttribute("pregunta", pregunta);
        
        // Redirigir a index.jsp
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Redirigir GET requests a index.jsp
        response.sendRedirect(request.getContextPath() + "/index.jsp");
    }
}
