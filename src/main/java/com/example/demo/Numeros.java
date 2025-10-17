package com.example.demo;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Numeros extends HttpServlet {
    private static final long serialVersionUID = 1L;
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        String[] numStrings = req.getParameterValues("Numeros");
        int[] numeros = new int[numStrings.length];
        for (int i = 0; i < numStrings.length; i++) {
            numeros[i] = Integer.parseInt(numStrings[i]);
        }
        Arrays.sort(numeros);
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Números Ordenados</title>");
        out.println("<style>");
        out.println("@import url('https://fonts.googleapis.com/css2?family=Playfair+Display:wght@700&family=Roboto:wght@400;500&display=swap');");
        out.println("body { margin:0; padding:0; height:100vh; display:flex; justify-content:center; align-items:center; "
        		+ "background: linear-gradient(135deg, #0a0f2e, #1c1d2a); color:#e0e0e0; font-family:'Roboto',sans-serif; }");
        out.println(".formulario { background:#141a2f; padding:2.5rem 3.5rem; border-radius:16px; box-shadow:0 0 30px rgba(0,255,255,0.2); width:350px; "
        		+ "text-align:center; position:relative; overflow:hidden; }");
        out.println(".formulario::before { content:''; position:absolute; top:-50%; left:-50%; "
        		+ "width:200%; height:200%; background:radial-gradient(circle at center, rgba(0,255,255,0.2), transparent 70%); "
        		+ "transform:rotate(30deg); pointer-events:none; animation:shimmer 8s linear infinite; }");
        out.println("@keyframes shimmer { 0% { transform: translate(-50%, -50%) rotate(30deg); } 100% { transform: translate(50%, 50%) rotate(30deg); } }");
        out.println("h1 { margin-bottom:2rem; color:#66ffff; font-family:'Playfair Display', serif; font-size:1.8rem; text-shadow:0 2px 8px rgba(0,255,255,0.5); }");
        out.println("ul { list-style:none; padding:0; }");
        out.println("li { background:#1e253f; margin:0.5rem 0; padding:0.6rem 0; border-radius:8px; box-shadow:0 0 8px rgba(102,255,255,0.3); }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='formulario'>");
        out.println("<h1>Números recibidos y acomodados:</h1>");
        out.println("<ul>");
        for (int n : numeros) {
            out.println("<li>" + n + "</li>");
        }
        out.println("</ul>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}