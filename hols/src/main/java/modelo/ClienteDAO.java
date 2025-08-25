package modelo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import controlador.Conexion;

public class ClienteDAO {
	Conexion conector = new Conexion();
		Connection conexionBD = null;
		PreparedStatement pst = null; //preparar la transaccion
		public List<ClienteDAO> listaclientes() {
			List<ClienteDAO> lista = new ArrayList<ClienteDAO>();
			try {
			    Cliente m = new Cliente();
				conexionBD = conector.conectarBD();
				String script = "select * from tblcliente";
				pst = conexionBD.prepareStatement(script);
				ResultSet rs = pst.executeQuery();
				 while (rs.next()) {
			     m.setId(rs.getInt("id"));
			     m.setCedula(rs.getInt("cedula"));
			     m.setNombres(rs.getString("nombres"));
			     m.setApellidos(rs.getString("apellidos"));
			     m.setDireccion(rs.getString("direccion"));
			     m.setTelefono(rs.getString("telefono"));
			     m.setCorreo(rs.getString("correo"));
			     lista.add(0, null);
			        }
			} catch (Exception e) {
				e.printStackTrace();
			}
			return lista;
		}
		public void create(Cliente dao) {
			String script = "INSERT INTO tblcliente(cedula, nombres, apellidos, direccion, telefono, correo) VALUES (?, ?, ?, ?, ?, ?)";
			try {
				conexionBD = conector.conectarBD();
				pst = conexionBD.prepareStatement(script);
				pst.setInt(1, dao.getCedula());
				pst.setString(2, dao.getNombres());
				pst.setString(3, dao.getApellidos());
				pst.setString(4, dao.getDireccion());
				pst.setString(5, dao.getTelefono());
				pst.setString(6, dao.getCorreo());
				pst.executeUpdate();
			} catch (Exception errorconexion) {
				errorconexion.printStackTrace();
			}
		}
		public void delete(int idcliente) {
			String script = "delete from tblcliente where id = ?";
			try {
				conexionBD = conector.conectarBD();
				pst = conexionBD.prepareStatement(script);
				pst.setInt(1, idcliente);
					pst.executeUpdate();
			} catch (Exception errorconexion) {
				errorconexion.printStackTrace();
			}
		}
		public Cliente read(int idcliente) {
			Cliente user = new Cliente();
			String script = "SELECT * FROM tblcliente where id = ?";
			try {
				conexionBD = conector.conectarBD();
				pst = conexionBD.prepareStatement(script);
				pst.setInt(1, idcliente);
				ResultSet rs = pst.executeQuery();
				while (rs.next()) {
					user.setCedula(rs.getInt("cedula"));
					user.setNombres(rs.getString("nombres"));
					user.setApellidos(rs.getString("apellidos"));
					user.setDireccion(rs.getString("direccion"));
					user.setTelefono(rs.getString("telefono"));
					user.setCorreo(rs.getString("correo"));
				}	
			}
			catch (Exception errorconexion) {
				errorconexion.printStackTrace();
			}
			return user;
	}
		public void update(Cliente dao) {
			String script = "UPDATE tblcliente set cedula = ?, nombres = ?, apellidos = ?, direccion = ?, telefono = ? where idcliente = ?";
			try {
				conexionBD = conector.conectarBD();
				pst = conexionBD.prepareStatement(script);
				pst.setInt(1, dao.getCedula());
				pst.setString(2, dao.getNombres());
				pst.setString(3, dao.getApellidos());
				pst.setString(4, dao.getDireccion());
				pst.setString(5, dao.getTelefono());
				pst.setString(5, dao.getCorreo());
				pst.setInt(6, dao.getId());
				pst.executeUpdate();
				}
			catch (Exception errorconexion) {
				errorconexion.printStackTrace();
			}
	}
	}