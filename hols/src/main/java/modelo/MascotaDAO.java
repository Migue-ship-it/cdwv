package modelo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import controlador.Conexion;

public class MascotaDAO {
	Conexion conector = new Conexion();
		Connection conexionBD = null;
		PreparedStatement pst = null; //preparar la transaccion
		public MascotaDAO() {
			conexionBD = conector.conectarBD();
		}
		public List<MascotaDAO> listaMascotas() {
			List<MascotaDAO> lista = new ArrayList<MascotaDAO>();
			try {
			     Mascota m = new Mascota();
				String script = "select * from tblmascota";
				pst = conexionBD.prepareStatement(script);
				ResultSet rs = pst.executeQuery();
				 while (rs.next()) {
			     m.setId(rs.getInt("id"));
			     m.setNombre(rs.getString("nombre"));
			     m.setTipo(rs.getString("tipo"));
			     m.setGenero(rs.getString("genero"));
			     m.setRaza(rs.getString("raza"));
			     m.setCodigo(rs.getInt("codigo"));
			     lista.add(0, null);
			        }
			} catch (Exception e) {
				e.printStackTrace();
			}
			return lista;
		}
		public void create(Mascota dao) {
			String script = "INSERT INTO tblmascota(nombre, tipo, genero, raza, codigo) VALUES (?, ?, ?, ?, ?)";
			try {
				pst = conexionBD.prepareStatement(script);
				pst.setString(1, dao.getNombre());
				pst.setString(2, dao.getTipo());
				pst.setString(3, dao.getGenero());
				pst.setString(4, dao.getRaza());
				pst.setInt(5, dao.getCodigo());
				pst.executeUpdate();
			} catch (Exception errorconexion) {
				errorconexion.printStackTrace();
			}
		}
		public void delete(int idmascota) {
			String script = "delete from tblmascota where id = ?";
			try {
				pst = conexionBD.prepareStatement(script);
				pst.setInt(1, idmascota);
				pst.executeUpdate();
			} catch (Exception errorconexion) {
				errorconexion.printStackTrace();
			}
		}
		public Mascota read(int idmascota) {
			Mascota user = new Mascota();
			String script = "SELECT * FROM tblmascota where id = ?";
			try {
				pst = conexionBD.prepareStatement(script);
				pst.setInt(1, idmascota);
				ResultSet rs = pst.executeQuery();
				while (rs.next()) {
					user.setNombre(rs.getString("nombre"));
					user.setTipo(rs.getString("tipo"));
					user.setGenero(rs.getString("genero"));
					user.setRaza(rs.getString("raza"));
					user.setCodigo(rs.getInt("codigo"));
				}	
			}
			catch (Exception errorconexion) {
				errorconexion.printStackTrace();
			}
			return user;
	}
		public void update(Mascota dao) {
			String script = "UPDATE tblmascota set nombre = ?, tipo = ?, genero = ?, raza = ?, codigo = ? where idmascota = ?";
			try {
				pst = conexionBD.prepareStatement(script);
				pst.setString(1, dao.getNombre());
				pst.setString(2, dao.getTipo());
				pst.setString(3, dao.getGenero());
				pst.setString(4, dao.getRaza());
				pst.setInt(5, dao.getCodigo());
				pst.setInt(6, dao.getId());
				pst.executeUpdate();
				}
			catch (Exception errorconexion) {
				errorconexion.printStackTrace();
			}
	}
	}