package ec.edu.espol.proyecto.model;

public class Medico {
    private static int contadorID = 3; // Inicia en 3 por los dos datos de prueba iniciales
    
    private String idMedico;
    private String nombreCompleto;
    private String especialidad;
    private String telefono;
    private String email;
    private String direccion;

    // Constructor 1: Para quemar los datos iniciales con ID fijo (M-01, M-02)
    public Medico(String idMedico, String nombreCompleto, String especialidad, String telefono, String email, String direccion) {
        this.idMedico = idMedico;
        this.nombreCompleto = nombreCompleto;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
    }

    // Constructor 2: Para nuevos médicos (Autoincremental seguro)
    public Medico(String nombreCompleto, String especialidad, String telefono, String email, String direccion) {
        this.idMedico = String.format("M-%02d", contadorID++);
        this.nombreCompleto = nombreCompleto;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
    }

    /**
     * Permite reiniciar el contador de ID si la lista se queda sin registros
     */
    public static void reiniciarContador() {
        contadorID = 1;
    }

    // Getters y Setters
    public String getIdMedico() { return idMedico; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getEspecialidad() { return especialidad; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    public String getDireccion() { return direccion; }
}
