package patronDiseno;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import baseDatos.ConexionBd;
import baseDatos.PacienteDTO;

public class PacienteDAO {
    // CREATE
    public void agregarPaciente(PacienteDTO p) {
        String sql = "INSERT INTO paciente (nombre, apellido_paterno, apellido_materno, correo) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionBd.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNombre());
            stmt.setString(2, p.getApellido_paterno());
            stmt.setString(3, p.getApellido_materno());
            stmt.setString(4, p.getCorreo());
            stmt.executeUpdate();
            System.out.println("Paciente agregado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // READ
    public List<PacienteDTO> obtenerPacientes() {
        List<PacienteDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM paciente";
        try (Connection conn = ConexionBd.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                PacienteDTO p = new PacienteDTO(
                        rs.getInt("id_paciente"),
                        rs.getString("nombre"),
                        rs.getString("apellido_paterno"),
                        rs.getString("apellido_materno"),
                        rs.getString("correo"),
                        rs.getTimestamp("fecha_registro")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // UPDATE
    public void actualizarPaciente(int id_paciente, String nuevoCorreo) {
        String sql = "UPDATE paciente SET correo=? WHERE id_paciente=?";
        try (Connection conn = ConexionBd.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nuevoCorreo);
            stmt.setInt(2, id_paciente);
            stmt.executeUpdate();
            System.out.println("Paciente actualizado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void eliminarPaciente(int id_paciente) {
        String sql = "DELETE FROM paciente WHERE id_paciente=?";
        try (Connection conn = ConexionBd.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id_paciente);
            stmt.executeUpdate();
            System.out.println("Paciente eliminado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

