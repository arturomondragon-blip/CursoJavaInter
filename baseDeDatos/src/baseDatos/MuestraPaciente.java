package baseDatos;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
public class MuestraPaciente extends ConexionBd {

    public List<PacienteDTO> obtenerPacientes() {
        List<PacienteDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM paciente where nombre='Edgar' or apellido_materno like '%Gar%'";
        try (Connection conn = super.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                PacienteDTO p = new PacienteDTO(
                        rs.getInt("id_paciente"),
                        rs.getString("nombre"),
                        rs.getString("apellido_paterno"),
                        rs.getString("apellido_materno")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public static void main(String[] args) {
        System.out.println("\n Lista de pacientes:");
        MuestraPaciente muestra = new MuestraPaciente();
        List<PacienteDTO> pacientes = muestra.obtenerPacientes();
        for (PacienteDTO p : pacientes) {
            System.out.println(p.getId_paciente() + " - " + p.getNombre() + " " + p.getApellido_paterno()+  p.getApellido_materno() 
                  );
        }
    }
}
