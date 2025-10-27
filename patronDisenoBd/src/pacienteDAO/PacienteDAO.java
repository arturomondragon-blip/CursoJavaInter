package pacienteDAO;
import pacienteDTO.PacienteDTO;
import java.util.List;

public interface PacienteDAO {
    void agregarPaciente(PacienteDTO p);
    List<PacienteDTO> obtenerPacientes();
    void actualizarPaciente(PacienteDTO p);
    void eliminarPaciente(int id_paciente);
}
