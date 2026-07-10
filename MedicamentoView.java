package ec.edu.espol.proyecto.view;

import ec.edu.espol.proyecto.model.Medicamento;
import java.util.ArrayList;
import java.util.Scanner;

public class MedicamentoView {
    private Scanner sc;

    public MedicamentoView() {
        this.sc = new Scanner(System.in);
    }

    public int mostrarSubMenuMedicamentos() {
        System.out.println("\n1.- Administrar medicamentos");
        System.out.println("Al ingresar a esta opción se visualiza un submenú");
        System.out.println("1. Lista de Medicamentos Activos.");
        System.out.println("2. Añadir Medicina.");
        System.out.println("3. Eliminar Medicina.");
        System.out.println("4. Registrar Toma.");
        System.out.println("5. Recarga de Medicina.");
        System.out.println("6. Recordatorio de recarga de medicina.");
        System.out.println("7. Regresar al Menú anterior");
        System.out.print("Seleccione una opción (1-7): ");
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void mostrarListaMedicamentosActivos(ArrayList<Medicamento> medicamentos) {
        System.out.println("======================================================================");
        System.out.println("SISTEMA DE CONTROL DE MEDICAMENTOS");
        System.out.println("======================================================================");
        System.out.println("[1.1. Lista de Medicamentos Activos]");
        System.out.println("Se encontraron " + medicamentos.size() + " medicamentos activos.");
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("%-3s | %-11s | %-15s | %-13s | %-12s\n", "ID", "NOMBRE", "PRESENTACIÓN", "FRECUENCIA", "STOCK/CANT.");
        System.out.println("----------------------------------------------------------------------");
        
        int totalTomasHoy = 0;
        boolean proximoAAgotarse = false;

        for (Medicamento m : medicamentos) {
            String presentacionDetalle = m.getPresentacion() + " " + m.getDosis();
            
            System.out.printf("%-3s | %-11s | %-15s | %-13s | %d unidades\n", 
                    m.getIdMedicamento(), 
                    m.getNombre(), 
                    presentacionDetalle, 
                    m.obtenerDetalleFrecuencia(), 
                    m.getStock());

            if (m.getTomasPorDia() == ec.edu.espol.proyecto.model.Enums.TomasPorDia.TRES_VECES_AL_DIA) totalTomasHoy += 3;
            else if (m.getTomasPorDia() == ec.edu.espol.proyecto.model.Enums.TomasPorDia.DOS_VECES_AL_DIA) totalTomasHoy += 2;
            else totalTomasHoy += 1;

            if (m.getStock() <= m.getCantidadUmbral()) proximoAAgotarse = true;
        }
        
        System.out.println("----------------------------------------------------------------------");
        System.out.println("Estadísticas rápidas:");
        System.out.println("-> Total de dosis administradas hoy: " + (medicamentos.isEmpty() ? 0 : totalTomasHoy));
        
        if (proximoAAgotarse) {
            System.out.println("-> Alertas: ¡Hay medicamentos próximos a agotarse!");
        } else {
            System.out.println("-> Alertas: Ningún medicamento está próximo a agotarse.");
        }
        System.out.println("======================================================================");
        System.out.print("Presione ENTER para regresar al Menú Medicamentos...");
        sc.nextLine();
    }

    // --- MÉTODOS AÑADIDOS PARA FORMULARIO 1.2 ---
    
    public void iniciarCabeceraFormulario() {
        System.out.println("======================================================================");
        System.out.println("SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)");
        System.out.println("======================================================================");
        System.out.println("[1.2. Añadir Medicina]");
        System.out.println("Por favor, ingrese los datos del nuevo medicamento:");
    }

    public String solicitarTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }

    public int solicitarEntero(String mensaje) {
        System.out.print(mensaje);
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public void mostrarPresentaciones() {
        System.out.println("3. Presentación:\n[1] Pastilla\n[2] Inyección\n[3] Solución\n[4] Gotas\n[5] Inhalador\n[6] Polvo");
    }

    public void mostrarFrecuenciasConsumo() {
        System.out.println("4. Frecuencia de consumo:\n[1] Cada día\n[2] Cada dos días\n[3] Días específicos de la semana\n[4] Cada X días\n[5] Cada X semanas\n[6] Cada X meses");
    }

    public void mostrarFrecuenciasDia() {
        System.out.println("5. Frecuencia del Día:\n[1] Una vez al día\n[2] Dos veces al día\n[3] Tres veces al día");
    }

    public void mostrarExitoRegistro(Medicamento m, String detalleFrecuenciaStr) {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("PROCESANDO REGISTRO...");
        System.out.println("----------------------------------------------------------------------");
        System.out.println("¡Éxito! El medicamento ha sido registrado correctamente:");
        System.out.println("-> Medicina: " + m.getNombre() + " (" + m.getStock() + " unidades en inventario)");
        System.out.println("-> Presentación: " + m.getPresentacion());
        System.out.println("-> Horario: " + detalleFrecuenciaStr + " (Dosis: " + m.getDosis() + ")");
        System.out.println("======================================================================");
    }

    public String consultarGeminiAI() {
        System.out.print("¿Desea consultar a Gemini AI para obtener un resumen sencillo sobre este medicamento? (S/N): ");
        return sc.nextLine().trim().toUpperCase();
    }

    public void pausarConsola() {
        System.out.print("Presione ENTER para regresar al Menú de Medicamentos...");
        sc.nextLine();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
    public void mostrarTablaSimplificadaEliminar(ArrayList<Medicamento> medicamentos) {
        System.out.println("======================================================================");
        System.out.println(" SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)");
        System.out.println("======================================================================");
        System.out.println("[1.3. Eliminar Medicina]");
        System.out.println("Listado actual de medicamentos en el sistema:");
        System.out.println("ID  | NOMBRE      | PRESENTACIÓN    | STOCK/CANT.");
        System.out.println("----------------------------------------------------------------------");
        for (Medicamento m : medicamentos) {
            String presentacionDetalle = m.getPresentacion() + " " + m.getDosis();
            System.out.printf("%-3s | %-11s | %-15s | %d unidades\n", 
                    m.getIdMedicamento(), 
                    m.getNombre(), 
                    presentacionDetalle, 
                    m.getStock());
        }
        System.out.println("----------------------------------------------------------------------");
    }

    /**
     * Muestra el bloque de advertencia antes de proceder con el borrado
     */
    public String confirmarEliminacionPasos(Medicamento m) {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("¡ADVERTENCIA: ESTA ACCIÓN NO SE PUEDE DESHACER!");
        System.out.println("----------------------------------------------------------------------");
        System.out.println("¿Está seguro de que desea eliminar permanentemente el medicamento?");
        String presentacionDetalle = m.getPresentacion() + " " + m.getDosis();
        System.out.println("[Medicina Seleccionada]: ID: " + m.getIdMedicamento() + " - " + m.getNombre() + " (" + presentacionDetalle + ")");
        System.out.print("¿Confirmar eliminación? (S/N): ");
        return sc.nextLine().trim().toUpperCase();
    }
    public void mostrarTablaRegistrarToma(ArrayList<Medicamento> medicamentos) {
        System.out.println("======================================================================");
        System.out.println(" SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)");
        System.out.println("======================================================================");
        System.out.println("[1.4. Registrar Toma]");
        System.out.println("Listado de medicamentos disponibles para toma:");
        System.out.println("ID  | NOMBRE      | PRESENTACIÓN    | DOSIS       | STOCK ACTUAL");
        System.out.println("----------------------------------------------------------------------");
        for (Medicamento m : medicamentos) {
            String presentacionDetalle = m.getPresentacion() + " " + m.getDosis();
            System.out.printf("%-3s | %-11s | %-15s | %-11s | %d unidades\n", 
                    m.getIdMedicamento(), 
                    m.getNombre(), 
                    presentacionDetalle,
                    m.getDosis(),
                    m.getStock());
        }
        System.out.println("----------------------------------------------------------------------");
    }

    /**
     * Muestra la interfaz de confirmación de tiempo automático o manual
     */
    public String confirmarTiempoSistema(String nombre, String dosis, String fechaAct, String horaAct) {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("REGISTRANDO TOMA...");
        System.out.println("----------------------------------------------------------------------");
        System.out.println("Medicamento seleccionado: " + nombre + " (Dosis: " + dosis + ")");
        System.out.println("¿Desea registrar la toma con la fecha y hora actual del sistema?");
        System.out.println("[Fecha actual: " + fechaAct + " | Hora actual: " + horaAct + "]");
        System.out.print("¿Confirmar? (S/N): ");
        return sc.nextLine().trim().toUpperCase();
    }
    public void mostrarTablaRecargaInventario(ArrayList<Medicamento> medicamentos) {
        System.out.println("======================================================================");
        System.out.println(" SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)");
        System.out.println("======================================================================");
        System.out.println("[Menú Principal > 1. Gestión > 1.5. Recarga de Medicina]");
        System.out.println("Listado actual de inventario:");
        System.out.println("ID  | NOMBRE      | PRESENTACIÓN    | STOCK ACTUAL");
        System.out.println("----------------------------------------------------------------------");
        for (Medicamento m : medicamentos) {
            String presentacionDetalle = m.getPresentacion() + " " + m.getDosis();
            System.out.printf("%-3s | %-11s | %-15s | %d unidades\n", 
                    m.getIdMedicamento(), 
                    m.getNombre(), 
                    presentacionDetalle, 
                    m.getStock());
        }
        System.out.println("----------------------------------------------------------------------");
    }

    /**
     * Formulario de confirmación de ingreso de stock
     */
    public String confirmarRecargaStock(String nombre, int stockActual, int cantidadAgregar) {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("RECARGA DE INVENTARIO");
        System.out.println("----------------------------------------------------------------------");
        System.out.println("Medicamento seleccionado: " + nombre + " (Stock actual: " + stockActual + " unidades)");
        // Se eliminó la línea duplicada que volvía a imprimir "> Ingrese la cantidad..."
        System.out.print("¿Confirmar el ingreso de " + cantidadAgregar + " unidades a " + nombre + "? (S/N): ");
        return sc.nextLine().trim().toUpperCase();
    }
    /**
     * 1.6. Recordatorio de Recarga - Tabla de Alertas de Inventario (FORMATO CORREGIDO)
     */
    public void mostrarTablaRecordatorioUmbral(ArrayList<Medicamento> medicamentos) {
        System.out.println("======================================================================");
        System.out.println("SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)");
        System.out.println("======================================================================");
        System.out.println("[Menú Principal > 1. Gestión > 1.6. Recordatorio de Recarga]");
        System.out.println("Configuración actual de alertas de inventario:");
        System.out.println("ID  | NOMBRE      | STOCK ACTUAL   | UMBRAL CONFIGURADO");
        System.out.println("----------------------------------------------------------------------");
        for (Medicamento m : medicamentos) {
            // Concatenamos "unidades" al stock antes de formatear el texto
            String stockConUnidades = m.getStock() + " unidades";
            String umbralStr = (m.getCantidadUmbral() == 0) ? "Sin activar (0)" : m.getCantidadUmbral() + " unidades";
            
            // Usamos %-14s para que la columna de stock no se descuadre con el texto largo
            System.out.printf("%-3s | %-11s | %-14s | %s\n", 
                    m.getIdMedicamento(), 
                    m.getNombre(), 
                    stockConUnidades, 
                    umbralStr);
        }
        System.out.println("----------------------------------------------------------------------");
    }

    
    public String confirmarConfiguracionUmbral(String nombre, int stockActual, int umbralNuevo) {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("CONFIGURAR UMBRAL DE ALERTA");
        System.out.println("----------------------------------------------------------------------");
        System.out.println("Medicamento seleccionado: " + nombre + " (Stock actual: " + stockActual + " unidades)");
        System.out.print("¿Confirmar que el sistema le notifique cuando " + nombre + " tenga " + umbralNuevo + " unidades o menos? (S/N): ");
        return sc.nextLine().trim().toUpperCase();
    }
    
}