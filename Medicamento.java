package ec.edu.espol.proyecto.model;

import java.time.LocalTime;
import java.util.List;
import java.time.LocalDateTime;
import java.util.ArrayList;

public abstract class Medicamento {
    private static int contadorID = 0;
    protected String idMedicamento;
    protected String nombre;
    protected Enums.PresentacionMedicamento presentacion; // Usando tu estructura de Enums
    protected String dosis;
    protected int stock;
    protected int cantidadUmbral;
    protected Enums.TomasPorDia tomasPorDia; // Usando tu estructura de Enums
        
    protected List<LocalTime> horariosToma = new ArrayList<>();
    protected List<LocalDateTime> historialTomas = new ArrayList<>();
    protected List<Recarga> historialRecarga = new ArrayList<>();
    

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
        this.horariosToma = (horariosToma != null) ? horariosToma : new ArrayList<>();
    }

    public void registrarToma(LocalDateTime fechaHora) {
        this.historialTomas.add(fechaHora);
        // Aquí reducirías el stock según la dosis si corresponde
    }

    public void recargarStock(int cantidad) {
        this.stock += cantidad;
    }

    public boolean verificarStockBajo() {
        return this.stock <= this.cantidadUmbral;
    }

    // Para Obligae a las clases hijas a implementar su propia lógica
    public abstract String obtenerDetalleFrecuencia();

    @Override
    public String toString() {
        return "Medicamento{" + "id='" + idMedicamento + "', nombre='" + nombre + "'}";
    }
    // Getters y Setters
public String getIdMedicamento() { return idMedicamento; }
    public String getNombre() { return nombre; }
    public Enums.PresentacionMedicamento getPresentacion() { return presentacion; }
    public String getDosis() { return dosis; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public int getCantidadUmbral() { return cantidadUmbral; }
    public void setCantidadUmbral(int cantidadUmbral) { this.cantidadUmbral = cantidadUmbral; }
    public Enums.TomasPorDia getTomasPorDia() { return tomasPorDia; }
    
    public List<LocalTime> getHorariosToma() { return horariosToma; }
    public List<LocalDateTime> getHistorialTomas() { return historialTomas; }
    public List<Recarga> getHistorialRecarga() { return historialRecarga; }
}
