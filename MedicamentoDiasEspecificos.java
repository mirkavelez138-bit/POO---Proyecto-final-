package ec.edu.espol.proyecto.model;

import java.time.LocalTime;
import java.util.List;

public class MedicamentoDiasEspecificos extends Medicamento {
    private List<String> diasSeleccionados;

    public MedicamentoDiasEspecificos(String idMedicamento, String nombre, Enums.PresentacionMedicamento presentacion, 
                                      String dosis, int stock, int cantidadUmbral, Enums.TomasPorDia tomasPorDia, 
                                      List<LocalTime> horariosToma, List<String> diasSeleccionados) {
        super(idMedicamento, nombre, presentacion, dosis, stock, cantidadUmbral, tomasPorDia, horariosToma);
        this.diasSeleccionados = diasSeleccionados;
    }

    @Override
    public String obtenerDetalleFrecuencia() {
        // En lugar de los días, colocamos únicamente la frecuencia del día para no romper la tabla
        switch (this.tomasPorDia) {
            case TRES_VECES_AL_DIA: return "Cada 8 horas";
            case DOS_VECES_AL_DIA: return "Cada 12 horas";
            case UNA_VEZ_AL_DIA: return "Cada 24 horas";
            default: return "Cada 24 horas";
        }
    }

    public List<String> getDiasSeleccionados() { return diasSeleccionados; }
}