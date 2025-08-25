package modelo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import controlador.Conexion;

public class ProductoDAO {
	Conexion conector = new Conexion();
		Connection conexionBD = null;
		PreparedStatement pst = null; //preparar la transaccion
		public List<ProductoDAO> listaproductos() {
			List<ProductoDAO> lista = new ArrayList<ProductoDAO>();
			try {
			    Producto m = new Producto();
				conexionBD = conector.conectarBD();
				String script = "select * from tblproducto";
				pst = conexionBD.prepareStatement(script);
				ResultSet rs = pst.executeQuery();
				 while (rs.next()) {
			     m.setId(rs.getInt("id"));
			     m.setCodigobarras(rs.getString("codigobarras"));
			     m.setNombre(rs.getString("nombre"));
			     m.setMarca(rs.getString("marca"));
			     m.setPrecio(rs.getString("precio"));
			     lista.add(0, null);
			        }
			} catch (Exception e) {
				e.printStackTrace();
			}
			return lista;
		}
		public void create(Producto dao) {
			String script = "INSERT INTO tblproducto(codigobarras, nombre, marca, precio) VALUES (?, ?, ?, ?)";
			try {
				conexionBD = conector.conectarBD();
				pst = conexionBD.prepareStatement(script);
				pst.setString(1, dao.getCodigobarras());
				pst.setString(2, dao.getNombre());
				pst.setString(3, dao.getMarca());
				pst.setString(4, dao.getPrecio());
				pst.executeUpdate();
			} catch (Exception errorconexion) {
				errorconexion.printStackTrace();
			}
		}
		public void delete(int idproducto) {
			String script = "delete from tblproducto where id = ?";
			try {
				conexionBD = conector.conectarBD();
				pst = conexionBD.prepareStatement(script);
				pst.setInt(1, idproducto);
					pst.executeUpdate();
			} catch (Exception errorconexion) {
				errorconexion.printStackTrace();
			}
		}
		public Producto read(int idproducto) {
			Producto user = new Producto();
			String script = "SELECT * FROM tblproducto where id = ?";
			try {
				conexionBD = conector.conectarBD();
				pst = conexionBD.prepareStatement(script);
				pst.setInt(1, idproducto);
				ResultSet rs = pst.executeQuery();
				while (rs.next()) {
					user.setCodigobarras(rs.getString("cedula"));
					user.setNombre(rs.getString("nombre"));
					user.setMarca(rs.getString("marca"));
					user.setPrecio(rs.getString("precio"));
				}	
			}
			catch (Exception errorconexion) {
				errorconexion.printStackTrace();
			}
			return user;
	}
		public void update(Producto dao) {
			String script = "UPDATE tblproducto set cedula = ?, nombre = ?, marca = ?, precio = ? where id = ?";
			try {
				conexionBD = conector.conectarBD();
				pst = conexionBD.prepareStatement(script);
				pst.setString(1, dao.getCodigobarras());
				pst.setString(2, dao.getNombre());
				pst.setString(3, dao.getMarca());
				pst.setString(4, dao.getPrecio());
				pst.setInt(5, dao.getId());
				pst.executeUpdate();
				}
			catch (Exception errorconexion) {
				errorconexion.printStackTrace();
			}
	}
	}