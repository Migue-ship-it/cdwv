package controlador;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Cliente;
import modelo.ClienteDAO;
import java.io.IOException;
import java.util.List;
@WebServlet("/ClienteServlet") // URL de acceso al servlet
public class ClienteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ClienteDAO dao; //objeto de la clase ClienteDAO
    public ClienteServlet() {
        super();
        dao = new ClienteDAO(); // DAO inicializado al crear el servlet
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        try {  //parámetro "action" de la URL (segun la opcion que se elija en el action "cliente.jsp"
            if ("delete".equalsIgnoreCase(action)) {
                int idCliente = Integer.parseInt(request.getParameter("id"));
                dao.delete(idCliente);
                response.sendRedirect(request.getContextPath() + "/ClienteServlet?action=list"); // Redirige a la lista de clientes después del action seleccionado
            } else if ("list".equalsIgnoreCase(action)) {
                List<Cliente> lista = dao.listaClientes();
                request.setAttribute("listaClientes", lista);
                request.getRequestDispatcher("/vista/listaClientes.jsp").forward(request, response);
            } else { // Cargar formulario por defecto
                request.getRequestDispatcher("/vista/cliente.jsp").forward(request, response);
            }
        } catch (Exception e) { //Manejo de errores en el servlet
            throw new ServletException("Error en ClienteServlet (GET): " + e.getMessage(), e);
        }
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        try {
            if ("create".equalsIgnoreCase(action)) {
                int idCliente = Integer.parseInt(request.getParameter("id"));
                int cedula = Integer.parseInt(request.getParameter("cedula"));
                String nombres = request.getParameter("nombres");
                String apellidos = request.getParameter("apellidos");
                String direccion = request.getParameter("direccion");
                String telefono = request.getParameter("telefono");
                String correo = request.getParameter("correo");
                Cliente Cliente = new Cliente(idCliente, cedula, nombres, apellidos, direccion, telefono, correo);
                dao.create(Cliente);  // guardar en el DAO la informacion asignada en el objeto
                response.sendRedirect(request.getContextPath() + "/ClienteServlet?action=list");
            } else if ("update".equalsIgnoreCase(action)) {
                int idCliente = Integer.parseInt(request.getParameter("id"));
                int cedula = Integer.parseInt(request.getParameter("cedula"));
                String nombres = request.getParameter("nombres");
                String apellidos = request.getParameter("apellidos");
                String direccion = request.getParameter("direccion");
                String telefono = request.getParameter("telefono");
                String correo = request.getParameter("correo");
                // Crear objeto basado en un constructor de la clase Cliente con las variables asignadas
                Cliente Cliente = new Cliente(idCliente, cedula, nombres, apellidos, direccion, telefono, correo);
                request.getRequestDispatcher("/vista/actualizarCliente.jsp").forward(request, response);
                request.setAttribute("Clientes", Cliente); //almacenar el objeto Cliente bajo la clave "Clientes" en la solicitud HTTP
                dao.update(Cliente);
                response.sendRedirect(request.getContextPath() + "/ClienteServlet?action=list");
            }
        } catch (Exception e) {
            throw new ServletException("Error en el servlet: " + e.getMessage());
        }
    }
}