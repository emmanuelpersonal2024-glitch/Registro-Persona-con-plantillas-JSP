
package controlador;

import dao.PersonaDao;
import modelo.PersonaModelo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/PersonaServlet")
public class PersonaServlet extends HttpServlet {

    private PersonaDao dao = new PersonaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        List<PersonaModelo> lista = dao.listar();
        request.setAttribute("listaPersonas", lista);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String documento = request.getParameter("txtDocumento");
        String nombre = request.getParameter("txtNombre");

        if (documento != null && !documento.trim().isEmpty() &&
            nombre != null && !nombre.trim().isEmpty()) {
            
            PersonaModelo p = new PersonaModelo(documento, nombre);
            dao.guardar(p);
        }

        response.sendRedirect("PersonaServlet");
    }
}
