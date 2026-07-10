package ec.edu.espol.proyecto.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ActividadFisica {
    private LocalDate fecha;
    private String nombreActividad;
    private int duracionMinutos;
    private String horario; // Mañana, Tarde, Noche

    public ActividadFisica(LocalDate fecha, String nombreActividad, int duracionMinutos, String horario) {
        this.fecha = fecha;
        this.nombreActividad = nombreActividad;
        this.duracionMinutos = duracionMinutos;
        this.horario = horario;
    }

    public String getFechaFormateada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fecha.format(formatter);
    }

    // Getters y Setters
    public LocalDate getFecha() { return fecha; }
    public String getNombreActividad() { return nombreActividad; }
    public int getDuracionMinutos() { return duracionMinutos; }
    public String getHorario() { return horario; }
    
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public void setNombreActividad(String nombreActividad) { this.nombreActividad = nombreActividad; }
    public void setDuracionMinutos(int duracionMinutos) { this.duracionMinutos = duracionMinutos; }
    public void setHorario(String horario) { this.horario = horario; }

    public String toString() {
        return "ActividadFisica{" +
                "fecha=" + fecha +
                ", nombreActividad='" + nombreActividad + '\'' +
                ", duracionMinutos=" + duracionMinutos +
                ", horario='" + horario + '\'' +
                '}';
    }
}