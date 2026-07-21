package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import db.ConexionBD;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class SampleController {

    @FXML
    private TextField txt_nombre;
    @FXML
    private TextField txt_apellido;
    @FXML
    private TextField txt_empresa;
    @FXML
    private TextField txt_telefono;
    @FXML
    private TextField txt_email;
    @FXML
    private TextField txt_direccion;
    @FXML
    private TextField txt_consultar;

    public void agendar() {
        String nombre = txt_nombre.getText();
        String apellido = txt_apellido.getText();
        String empresa = txt_empresa.getText();
        String telefono = txt_telefono.getText();
        String email = txt_email.getText();
        String direccion = txt_direccion.getText();

        if (nombre.isEmpty() || apellido.isEmpty() || telefono.isEmpty()) {
            System.out.println("Error: Los campos obligatorios no pueden estar vacíos.");
            return;
        }

        try (Connection conexion = ConexionBD.conectar()) {
            String sql = "INSERT INTO agenda (Nombre, Apellido, Empresa, Telefono, Email, Direccion) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conexion.prepareStatement(sql);
            stmt.setString(1, nombre);
            stmt.setString(2, apellido);
            stmt.setString(3, empresa);
            stmt.setString(4, telefono);
            stmt.setString(5, email);
            stmt.setString(6, direccion);

            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Contacto registrado exitosamente.");
            } else {
                System.out.println("No se pudo registrar el contacto.");
            }
        } catch (SQLException e) {
            System.err.println("Error al registrar: " + e.getMessage());
        }
    }

    public void modificar() {
        String nombre = txt_nombre.getText();
        String apellido = txt_apellido.getText();
        String empresa = txt_empresa.getText();
        String telefono = txt_telefono.getText(); // Este debe contener el número original
        String email = txt_email.getText();
        String direccion = txt_direccion.getText();

        if (telefono.isEmpty()) {
            System.out.println("Error: El número de teléfono no puede estar vacío para modificar el contacto.");
            return;
        }

        try (Connection conexion = ConexionBD.conectar()) {
            String sql = "UPDATE agenda SET Nombre = ?, Apellido = ?, Empresa = ?, Email = ?, Direccion = ? WHERE Telefono = ?";
            PreparedStatement stmt = conexion.prepareStatement(sql);
            stmt.setString(1, nombre);
            stmt.setString(2, apellido);
            stmt.setString(3, empresa);
            stmt.setString(4, email);
            stmt.setString(5, direccion);
            stmt.setString(6, telefono);

            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Contacto modificado exitosamente.");
            } else {
                System.out.println("No se pudo modificar el contacto. Verifica que el número de teléfono sea correcto.");
            }
        } catch (SQLException e) {
            System.err.println("Error al modificar: " + e.getMessage());
        }
    }



    public void eliminar() {
        String telefonoConsulta = txt_consultar.getText();

        if (telefonoConsulta.isEmpty()) {
            System.out.println("Error: Debe ingresar un número de teléfono para eliminar el contacto.");
            return;
        }

        try (Connection conexion = ConexionBD.conectar()) {
            String sql = "DELETE FROM agenda WHERE Telefono = ?";
            PreparedStatement stmt = conexion.prepareStatement(sql);
            stmt.setString(1, telefonoConsulta);

            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Contacto eliminado exitosamente.");
            } else {
                System.out.println("No se encontró un contacto con el número especificado.");
            }
        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
        }
    }

    public void consultar() {
        String telefonoConsulta = txt_consultar.getText();

        if (telefonoConsulta.isEmpty()) {
            System.out.println("Error: Debe ingresar un número de teléfono para consultar.");
            return;
        }

        try (Connection conexion = ConexionBD.conectar()) {
            String sql = "SELECT * FROM agenda WHERE Telefono = ?";
            PreparedStatement stmt = conexion.prepareStatement(sql);
            stmt.setString(1, telefonoConsulta);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                txt_nombre.setText(rs.getString("Nombre"));
                txt_apellido.setText(rs.getString("Apellido"));
                txt_empresa.setText(rs.getString("Empresa"));
                txt_telefono.setText(rs.getString("Telefono"));
                txt_email.setText(rs.getString("Email"));
                txt_direccion.setText(rs.getString("Direccion"));
                System.out.println("Contacto encontrado.");
            } else {
                System.out.println("No se encontró un contacto con el número especificado.");
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar: " + e.getMessage());
        }
    }
}

