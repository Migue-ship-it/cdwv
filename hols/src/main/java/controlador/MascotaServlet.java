package controlador;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Mascota;
import modelo.MascotaDAO;
import java.io.IOException;
//Implementacion del servlet adaptado a la clase MascotaServlet

@WebServlet("/MascotaServlet")
public class MascotaServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private MascotaDAO dao;
    Mascota m = new Mascota();

    public MascotaServlet() {
        super();
        dao = new MascotaDAO();
    }
@Override
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	response.setContentType("text/html");
    String action = request.getParameter("accion");
    //condicional para que las acciones CRUD tengan valor a listar
    if (action == null) action = "listar";
    switch (action) {
    case "agregar":
        request.getRequestDispatcher("mascotas/mascota.jsp").forward(request, response);
        break;

    case "listar":
        request.setAttribute("lista", dao.listaMascotas());
        request.getRequestDispatcher("mascotas/lecturaMascota.jsp").forward(request, response);
        break;

    case "editar":
    	 int idMascota = Integer.parseInt(request.getParameter("id"));
         request.setAttribute("id", idMascota);
         request.getRequestDispatcher("mascotas/actualizarMascota.jsp").forward(request, response);
        break;
        
    case "eliminar":
        int idBorrar = Integer.parseInt(request.getParameter("id"));
        dao.delete(idBorrar);
        response.sendRedirect("MascotaServlet?accion=listar");
        break;
    default:
        response.sendRedirect("MascotaServlet?accion=listar");
}
}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	        String action = request.getParameter("accion");

	        if ("guardar".equals(action)) {
	            m.setNombre(request.getParameter("nombre"));
	            m.setTipo(request.getParameter("tipo"));
	            m.setGenero(request.getParameter("genero"));
	            m.setRaza(request.getParameter("raza"));
	            m.setCodigo(Integer.parseInt(request.getParameter("codigo")));
	            dao.create(m);
	            response.sendRedirect("MascotaServlet?accion=listar");
	        }

	        if ("actualizar".equals(action)) {
	            m.setId(Integer.parseInt(request.getParameter("id")));
	            m.setNombre(request.getParameter("nombre"));
	            m.setTipo(request.getParameter("tipo"));
	            m.setGenero(request.getParameter("genero"));
	            m.setRaza(request.getParameter("raza"));
	            m.setCodigo(Integer.parseInt(request.getParameter("codigo")));
	            dao.update(m);
	            response.sendRedirect("MascotaServlet?accion=listar");
	        }
	}
}