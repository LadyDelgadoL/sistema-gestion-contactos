package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
	
	private static final String URL = "jdbc:mysql://localhost:3306/bd_agenda";
	private static final String USER = "root"; // Usuario de MySQL
	private static final String PASSWORD = ""; // Sin contraseña
	
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			System.err.println("Error al cargar el driver de MySQL: " + e.getMessage());
		}
	 }
	
	
	public static Connection conectar() {
		Connection conexion = null;
		try {
			conexion = DriverManager.getConnection(URL, USER, PASSWORD);
			System.out.println("Conexión exitosa a la base de datos de Lady's Contacts");
		} catch (SQLException e) {
			System.err.println("Error al conectar con la base de datos de Lady's Contacts:" + e.getMessage());
		}
		return conexion;
	}
	
	public static boolean isConnectionValid() {
		try (Connection conexion = conectar()) {
			return conexion != null && !conexion.isClosed();
		} catch (SQLException e) {
			System.err.println("Error al verificar la conexión de Lady's Contacts: " + e.getMessage());
			return false;
		}
	}
	
	public static void main(String[] args) {
		if (isConnectionValid()) {
			System.out.println("Conexión válida. Puedes registrar datos enLady's Letters.");
		} else {
			System.out.println("Error al conectar con la base de datos de Lady's Letters.");
		}
	}

}
