package ec.edu.espol.proyecto.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class CitaMedica {
    private static int contadorID = 3; // Empieza en 3 ya que C-01 y C-02 son de prueba
    
    private String idCita;
    private String titulo;
    private Medico medicoAsignado;
    private LocalDateTime fechaHora;

    // Constructor 1: Para quemar datos iniciales (C-01, C-02)
    public CitaMedica(String idCita, String titulo, Medico medicoAsignado, LocalDateTime fechaHora) {
        this.idCita = idCita;
        this.titulo = titulo;
        this.medicoAsignado = medicoAsignado;
        this.fechaHora = fechaHora;
    }

    // Constructor 2: Para nuevas citas programadas por el usuario
    public CitaMedica(String titulo, Medico medicoAsignado, LocalDateTime fechaHora) {
        this.idCita = String.format("C-%02d", contadorID++);
        this.titulo = titulo;
        this.medicoAsignado = medicoAsignado;
        this.fechaHora = fechaHora;
    }

    public static void reiniciarContador() {
        contadorID = 1;
    }

    public String getFechaHoraFormateada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm");
        return fechaHora.format(formatter);
    }

    /**
     * Devuelve la fecha en formato largo: "Viernes 12 de Junio de 2026 a las 10:15"
     */
    public String getFechaHoraExitoFormateada() {
        // Formateador con idioma español para el día y mes capitalizados
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE dd 'de' MMMM 'de' yyyy 'a las' HH:mm", new Locale("es", "EC"));
        String resultado = fechaHora.format(formatter);
        // Capitalizar la primera letra (ej: "viernes" -> "Viernes")
        return resultado.substring(0, 1).toUpperCase() + resultado.substring(1);
    }

    // Getters
    public String getIdCita() { return idCita; }
    public String getTitulo() { return titulo; }
    public Medico getMedicoAsignado() { return medicoAsignado; }
    public LocalDateTime getFechaHora() { return fechaHora; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setMedicoAsignado(Medico medicoAsignado) { this.medicoAsignado = medicoAsignado; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
    public void setIdCita(String idCita) { this.idCita = idCita; }
    
    public String toString() {
        return "CitaMedica{" +
                "idCita='" + idCita + '\'' +
                ", titulo='" + titulo + '\'' +
                ", medicoAsignado=" + medicoAsignado +
                ", fechaHora=" + fechaHora +
                '}';
    }
}