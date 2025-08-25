package modelo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import controlador.Conexion;

public class VacunaDAO {
	Conexion conector = new Conexion();
		Connection conexionBD = null;
		PreparedStatement pst = null; //preparar la transaccion
		public List<VacunaDAO> listavacunas() {
			List<VacunaDAO> lista = new ArrayList<VacunaDAO>();
			try {
			    Vacuna m = new Vacuna();
				conexionBD = conector.conectarBD();
				String script = "select * from tblvacuna";
				pst = conexionBD.prepareStatement(script);
				ResultSet rs = pst.executeQuery();
				 while (rs.next()) {
			     m.setId(rs.getInt("id"));
			     m.setNombre(rs.getString("nombre"));
			     m.setCodigo(rs.getInt("codigo"));
			     m.setDosis(rs.getInt("dosis"));
			     m.setEnfermedad(rs.getString("enfermedad"));
			     lista.add(0, null);
			        }
			} catch (Exception e) {
				e.printStackTrace();
			}
			return lista;
		}
		public void create(Vacuna dao) {
			String script = "INSERT INTO tblvacuna(nombre, codigo, dosis, enfermedad) VALUES (?, ?, ?, ?)";
			try {
				conexionBD = conector.conectarBD();
				pst = conexionBD.prepareStatement(script);
				pst.setString(1, dao.getNombre());
				pst.setInt(2, dao.getCodigo());
				pst.setInt(3, dao.getDosis());
				pst.setString(4, dao.getEnfermedad());
				pst.executeUpdate();
			} catch (Exception errorconexion) {
				errorconexion.printStackTrace();
			}
		}
		public void delete(int idvacuna) {
			String script = "delete from tblvacuna where id = ?";
			try {
				conexionBD = conector.conectarBD();
				pst = conexionBD.prepareStatement(script);
				pst.setInt(1, idvacuna);
					pst.executeUpdate();
			} catch (Exception errorconexion) {
				errorconexion.printStackTrace();
			}
		}
		public Vacuna read(int idvacuna) {
			Vacuna user = new Vacuna();
			String script = "SELECT * FROM tblvacuna where id = ?";
			try {
				conexionBD = conector.conectarBD();
				pst = conexionBD.prepareStatement(script);
				pst.setInt(1, idvacuna);
				ResultSet rs = pst.executeQuery();
				while (rs.next()) {
					user.setNombre(rs.getString("nombre"));
					user.setCodigo(rs.getInt("codigo"));
					user.setDosis(rs.getInt("dosis"));
					user.setEnfermedad(rs.getString("enfermedad"));
				}	
			}
			catch (Exception errorconexion) {
				errorconexion.printStackTrace();
			}
			return user;
	}
		public void update(Vacuna dao) {
			String script = "UPDATE tblvacuna set nombre = ?, codigo = ?, dosis = ?, enfermedad = ? where id = ?";
			try {
				conexionBD = conector.conectarBD();
				pst = conexionBD.prepareStatement(script);
				pst.setString(1, dao.getNombre());
				pst.setInt(2, dao.getCodigo());
				pst.setInt(3, dao.getDosis());
				pst.setString(4, dao.getEnfermedad());
				pst.setInt(5, dao.getId());
				pst.executeUpdate();
				}
			catch (Exception errorconexion) {
				errorconexion.printStackTrace();
			}
	}
	}