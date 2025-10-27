package pacienteDAOImpl;
import conexion.ConexionBd;
import pacienteDAO.PacienteDAO;
import pacienteDTO.PacienteDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAOImpl implements PacienteDAO {
    @Override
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

    @Override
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

    @Override
    public void actualizarPaciente(PacienteDTO p) {
        String sql = "UPDATE paciente SET nombre=?, apellido_paterno=?, apellido_materno=?, correo=? WHERE id_paciente=?";
        try (Connection conn = ConexionBd.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNombre());
            stmt.setString(2, p.getApellido_paterno());
            stmt.setString(3, p.getApellido_materno());
            stmt.setString(4, p.getCorreo());
            stmt.setInt(5, p.getId_paciente());
            stmt.executeUpdate();
            System.out.println("Paciente actualizado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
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
