package ec.edu.espol.proyecto.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class NotaSalud {
    private LocalDateTime fechaHora;
    private String descripcion;

    public NotaSalud(LocalDateTime fechaHora, String descripcion) {
        this.fechaHora = fechaHora;
        this.descripcion = descripcion;
    }

    /**
     * Retorna el formato exacto exigido por la cabecera de la tabla: DD/MM/AAAA - HH:MM
     */
    public String getFechaHoraFormateada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm");
        return fechaHora.format(formatter);
    }

    // Getters y Setters
    public LocalDateTime getFechaHora() { return fechaHora; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String toString() {
        return "NotaSalud{" +
                "fechaHora=" + fechaHora +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}