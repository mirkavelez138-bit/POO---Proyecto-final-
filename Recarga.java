package ec.edu.espol.proyecto.model;

import java.time.LocalDateTime;

public class Recarga {
    private String idMedicamento;
    private String nombreMedicamento;
    private int cantidadAgregada;
    private LocalDateTime fechaHora;

    public Recarga(String idMedicamento, String nombreMedicamento, int cantidadAgregada) {
        this.idMedicamento = idMedicamento;
        this.nombreMedicamento = nombreMedicamento;
        this.cantidadAgregada = cantidadAgregada;
        this.fechaHora = LocalDateTime.now();
    }

    // Getters
    public String getIdMedicamento() { return idMedicamento; }
    public String getNombreMedicamento() { return nombreMedicamento; }
    public int getCantidadAgregada() { return cantidadAgregada; }
    public LocalDateTime getFechaHora() { return fechaHora; }
}