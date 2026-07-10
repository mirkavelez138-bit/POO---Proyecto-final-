package ec.edu.espol.proyecto.model;

import java.time.LocalDateTime;

public class Recarga {
    private int cantidadAgregada;
    private LocalDateTime fechaHora;

    public Recarga(LocalDateTime fehaHora, int cantidad ){
        this.fechaHora = LocalDateTime.now();
        this.cantidadAgregada = cantidadAgregada;
    }

    // Getters
    public String getIdMedicamento() { return idMedicamento; }
    public String getNombreMedicamento() { return nombreMedicamento; }
    public int getCantidadAgregada() { return cantidadAgregada; }
    public LocalDateTime getFechaHora() { return fechaHora; }
}
