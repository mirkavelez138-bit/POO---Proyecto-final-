package ec.edu.espol.proyecto.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class MedicamentoTomaPersonalizada extends Medicamento {
    private int intervalo;
    private String tipoIntervalo; 
    private LocalDate fechaInicio;

    public MedicamentoTomaPersonalizada(String idMedicamento, String nombre, Enums.PresentacionMedicamento presentacion, 
                                        String dosis, int stock, int cantidadUmbral, Enums.TomasPorDia tomasPorDia, 
                                        List<LocalTime> horariosToma, int intervalo, String tipoIntervalo, LocalDate fechaInicio) {
        super(idMedicamento, nombre, presentacion, dosis, stock, cantidadUmbral, tomasPorDia, horariosToma);
        this.intervalo = intervalo;
        this.tipoIntervalo = tipoIntervalo;
        this.fechaInicio = fechaInicio;
    }

    @Override
    public String obtenerDetalleFrecuencia() {
        // Para intervalos raros (ej: Cada 3 semanas), se conserva el formato compacto de tiempo
        return "Cada " + intervalo + " " + tipoIntervalo.toLowerCase();
    }
}