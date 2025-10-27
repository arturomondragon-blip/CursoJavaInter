package baseDatos;
import java.sql.Timestamp;

public class PacienteDTO {
    private int id_paciente;
    private String nombre;
    private String apellido_paterno;
    private String apellido_materno;
    private String correo;
    private Timestamp fecha_registro;
    // Constructor completo (para lectura de BD)
    public PacienteDTO(int id_paciente, String nombre, String apellido_paterno, String apellido_materno, String correo, Timestamp fecha_registro) {
        this.id_paciente = id_paciente;
        this.nombre = nombre;
        this.apellido_paterno = apellido_paterno;
        this.apellido_materno = apellido_materno;
        this.correo = correo;
        this.fecha_registro = fecha_registro;
    }
    public PacienteDTO(int id_paciente, String nombre, String apellido_paterno) {
        this.id_paciente = id_paciente;
        this.nombre = nombre;
        this.apellido_paterno = apellido_paterno;
       
    }
    public PacienteDTO(int id_paciente, String nombre, String apellido_paterno, String apellido_materno) {
        this.id_paciente = id_paciente;
        this.nombre = nombre;
        this.apellido_paterno = apellido_paterno;
        this.apellido_materno = apellido_materno;
       
    }
    // Constructor para nuevos pacientes (sin fecha ni id)
    public PacienteDTO(String nombre, String apellido_paterno, String apellido_materno, String correo) {
        this.nombre = nombre;
        this.apellido_paterno = apellido_paterno;
        this.apellido_materno = apellido_materno;
        this.correo = correo;
    }
    public PacienteDTO(String correo) {
        this.correo = correo;
    }
    // Getters y setters
    public int getId_paciente() { return id_paciente; }
    public void setId_paciente(int id_paciente) { this.id_paciente = id_paciente; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido_paterno() { return apellido_paterno; }
    public void setApellido_paterno(String apellido_paterno) { this.apellido_paterno = apellido_paterno; }

    public String getApellido_materno() { return apellido_materno; }
    public void setApellido_materno(String apellido_materno) { this.apellido_materno = apellido_materno; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public Timestamp getFecha_registro() { return fecha_registro; }
    public void setFecha_registro(Timestamp fecha_registro) { this.fecha_registro = fecha_registro; }
}
