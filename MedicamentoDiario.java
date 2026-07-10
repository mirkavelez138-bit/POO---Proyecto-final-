package ec.edu.espol.proyecto.model;

import java.time.LocalTime;
import java.util.List;

public class MedicamentoDiario extends Medicamento {
    private boolean esCadaDosDias;

    public MedicamentoDiario(String idMedicamento, String nombre, Enums.PresentacionMedicamento presentacion, 
                             String dosis, int stock, int cantidadUmbral, Enums.TomasPorDia tomasPorDia, 
                             List<LocalTime> horariosToma, boolean esCadaDosDias) {
        super(idMedicamento, nombre, presentacion, dosis, stock, cantidadUmbral, tomasPorDia, horariosToma);
        this.esCadaDosDias = esCadaDosDias;
    }

    @Override
    public String obtenerDetalleFrecuencia() {
        if (esCadaDosDias) {
            return "Cada 48 horas";
        }
        switch (this.tomasPorDia) {
            case TRES_VECES_AL_DIA: return "Cada 8 horas";
            case DOS_VECES_AL_DIA: return "Cada 12 horas";
            case UNA_VEZ_AL_DIA: return "Cada 24 horas";
            default: return "Cada 24 horas";
        }
    }
}