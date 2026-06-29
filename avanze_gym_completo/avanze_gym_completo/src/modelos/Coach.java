package modelos;

public class Coach {
    private String cedula;
    private String nombre;
    private String apellido;
    private String especialidad;
    private String telefono;
    private String correo;
    private String horario;

    public Coach(String cedula, String nombre, String apellido, String especialidad,
                 String telefono, String correo, String horario) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.correo = correo;
        this.horario = horario;
    }

    public String getCedula() { return cedula; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getNombreCompleto() { return nombre + " " + apellido; }
    public String getEspecialidad() { return especialidad; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public String getHorario() { return horario; }

    public void mostrarPerfil() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.printf("║    PERFIL DEL COACH                                     ║%n");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.printf("║  Nombre:        %-41s ║%n", getNombreCompleto());
        System.out.printf("║  Especialidad:  %-41s ║%n", especialidad);
        System.out.printf("║  Teléfono:      %-41s ║%n", telefono);
        System.out.printf("║  Correo:        %-41s ║%n", correo);
        System.out.printf("║  Horario:       %-41s ║%n", horario);
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }
}
