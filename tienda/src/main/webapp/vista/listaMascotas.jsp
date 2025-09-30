<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.List, modelo.Mascota"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Listado de Mascotas</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">
    <h1 class="mb-4">Mascotas registradas</h1>
    <a href="${pageContext.request.contextPath}/MascotaServlet?action=create" class="btn btn-success mb-3">Agregar mascota</a>
    <div class="table-responsive">
        <table class="table table-bordered table-striped">
            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Tipo</th>
                    <th>Género</th>
                    <th>Raza</th>
                    <th>Código</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <%
                    List<Mascota> lista = (List<Mascota>) request.getAttribute("listaMascotas");
                if (lista != null && !lista.isEmpty()) {
                        for (Mascota manpulacionDatos : lista) {
                %>
                    <tr>
                        <td><%= manpulacionDatos.getId() %></td>
                        <td><%= manpulacionDatos.getNombre() %></td>
                        <td><%= manpulacionDatos.getTipo() %></td>
                        <td><%= manpulacionDatos.getGenero() %></td>
                        <td><%= manpulacionDatos.getRaza() %></td>
                        <td><%= manpulacionDatos.getCodigo() %></td>
                        <td>
                            <a href="<%= request.getContextPath() %>/MascotaServlet?action=update&id=<%= manpulacionDatos.getId() %>" 
                               class="btn btn-warning btn-sm">Editar</a>
                            <a href="<%= request.getContextPath() %>/MascotaServlet?action=delete&id=<%= manpulacionDatos.getId() %>" 
                               class="btn btn-danger btn-sm">Eliminar</a>
                        </td>
                    </tr>
                <%
                        }
                    }
                %>
            </tbody>
        </table>
    </div>
</body>
</html>