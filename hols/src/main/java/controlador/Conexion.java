package controlador;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class Conexion {
		public Connection conectarBD(){ //metodo con el objeto connection
			Connection connection = null;
			String url = "jdbc:mysql://localhost:3306/bd_tiendamascotas?useSSL=false&serverTimezone=UTC";
			String user = "root";
			String password = "2556229";
			try {//String de conexion definiendo los parametros de conexion para conectar con la BD
					Class.forName("com.mysql.cj.jdbc.Driver");
					connection = DriverManager.getConnection(url, user, password);
					System.out.println("Conectado a la base de datos");
				} catch (SQLException noconexion) {
					System.err.println("Error: "+noconexion.getMessage());//muestra del error a la BD
				} catch (ClassNotFoundException e) {
					System.err.println("Error driver: " + e.getMessage());		
					}
				return connection;
		}
	}
