package ec.edu.espol.proyecto.model;

import java.time.LocalTime;
import java.util.List;

public abstract class Medicamento {
    protected String idMedicamento;
    protected String nombre;
    protected Enums.PresentacionMedicamento presentacion; // Usando tu estructura de Enums
    protected String dosis;
    protected int stock;
    protected int cantidadUmbral;
    protected Enums.TomasPorDia tomasPorDia; // Usando tu estructura de Enums
    protected List<LocalTime> horariosToma;

    public Medicamento(String idMedicamento, String nombre, Enums.PresentacionMedicamento presentacion, 
                       String dosis, int stock, int cantidadUmbral, Enums.TomasPorDia tomasPorDia, 
                       List<LocalTime> horariosToma) {
        this.idMedicamento = idMedicamento;
        this.nombre = nombre;
        this.presentacion = presentacion;
        this.dosis = dosis;
        this.stock = stock;
        this.cantidadUmbral = cantidadUmbral;
        this.tomasPorDia = tomasPorDia;
        this.horariosToma = horariosToma;
    }

    public abstract String obtenerDetalleFrecuencia();

    // Getters y Setters
    public String getIdMedicamento() { return idMedicamento; }
    public String getNombre() { return nombre; }
    public Enums.PresentacionMedicamento getPresentacion() { return presentacion; }
    public String getDosis() { return dosis; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public int getCantidadUmbral() { return cantidadUmbral; }
    public void setCantidadUmbral(int cantidadUmbral) {
        this.cantidadUmbral = cantidadUmbral;
    }
    public Enums.TomasPorDia getTomasPorDia() { return tomasPorDia; }
    public List<LocalTime> getHorariosToma() { return horariosToma; }
}