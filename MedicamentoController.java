package ec.edu.espol.proyecto.controller;

import ec.edu.espol.proyecto.model.Enums;
import ec.edu.espol.proyecto.model.Medicamento;
import ec.edu.espol.proyecto.model.MedicamentoDiario;
import ec.edu.espol.proyecto.model.MedicamentoDiasEspecificos;
import ec.edu.espol.proyecto.model.MedicamentoTomaPersonalizada;
import ec.edu.espol.proyecto.model.PerfilUsuario;
import ec.edu.espol.proyecto.view.MedicamentoView;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MedicamentoController {
    private MedicamentoView view;
    private PerfilUsuario perfilActual;

    /**
     * Constructor del controlador de medicamentos.
     * Carga datos de prueba si el perfil está completamente nuevo para validar la tabla.
     */
    public MedicamentoController(PerfilUsuario perfilActual) {
        this.view = new MedicamentoView();
        this.perfilActual = perfilActual;

        // Inyección de datos de prueba usando la estructura interna de Enums
        if (this.perfilActual.getMisMedicamentos().isEmpty()) {
            this.perfilActual.getMisMedicamentos().add(new MedicamentoDiario("001", "Paracetamol", Enums.PresentacionMedicamento.Pastilla, "1 pastilla", 20, 3, Enums.TomasPorDia.TRES_VECES_AL_DIA, Arrays.asList(LocalTime.of(8,0), LocalTime.of(16,0), LocalTime.of(0,0)), false));
            this.perfilActual.getMisMedicamentos().add(new MedicamentoDiario("002", "Ibuprofeno", Enums.PresentacionMedicamento.Pastilla, "1 pastilla", 15, 2, Enums.TomasPorDia.DOS_VECES_AL_DIA, Arrays.asList(LocalTime.of(9,0), LocalTime.of(21,0)), false));
            this.perfilActual.getMisMedicamentos().add(new MedicamentoDiario("003", "Loratadina", Enums.PresentacionMedicamento.Solución, "5ml", 2, 1, Enums.TomasPorDia.UNA_VEZ_AL_DIA, Arrays.asList(LocalTime.of(10,0)), false));
        }
    }

    /**
     * Ciclo principal del submenú del módulo de medicamentos.
     */
    public void iniciarModuloMedicamentos() {
        boolean regresar = false;
        while (!regresar) {
            int opcion = view.mostrarSubMenuMedicamentos();
            switch (opcion) {
                case 1:
                    view.mostrarListaMedicamentosActivos(perfilActual.getMisMedicamentos());
                    break;
                case 2:
                    ejecutarAnadirMedicina();
                    break;
                case 3:
                    ejecutarEliminarMedicina();
                    break;
                case 4:
                    ejecutarRegistrarToma();
                    break;
                case 5:
                    ejecutarRecargaMedicina();
                    break;
                case 6:
                    ejecutarConfigurarRecordatorio();
                    break;
                case 7:
                    view.mostrarMensaje("Regresando al menú del perfil...");
                    regresar = true;
                    break;
                default:
                    view.mostrarMensaje("Opción inválida. Ingrese un número entre 1 y 7.");
                    break;
            }
        }
    }

    /**
     * 1.2. Añadir Medicina
     * Recopila la información dinámica interactuando con la vista y genera el objeto del modelo.
     */
    private void ejecutarAnadirMedicina() {
        view.iniciarCabeceraFormulario();

        String nombre = view.solicitarTexto("1. Nombre del Medicamento: ");
        int inventario = view.solicitarEntero("2. Cantidad de unidades disponibles (inventario): ");
        
        // 3. Presentación
        view.mostrarPresentaciones();
        int opPres = view.solicitarEntero("Seleccione una opción (1-6): ");
        Enums.PresentacionMedicamento presentacion = Enums.PresentacionMedicamento.Pastilla;
        if (opPres == 2) presentacion = Enums.PresentacionMedicamento.Inyección;
        else if (opPres == 3) presentacion = Enums.PresentacionMedicamento.Solución;
        else if (opPres == 4) presentacion = Enums.PresentacionMedicamento.Gotas;
        else if (opPres == 5) presentacion = Enums.PresentacionMedicamento.Inhalador;
        else if (opPres == 6) presentacion = Enums.PresentacionMedicamento.Polvo;

        // 4. Frecuencia de Consumo
        view.mostrarFrecuenciasConsumo();
        int opFrec = view.solicitarEntero("Seleccione una opción (1-6): ");
        
        List<String> diasEspecificos = new ArrayList<>();
        int intervalo = 1;
        String tipoIntervalo = "Días";
        String detalleDiasFrecuencia = "";

        if (opFrec == 3) {
            String diasStr = view.solicitarTexto("> Seleccione los días (separe con comas, ej: L,Mi,V): ");
            String[] tokens = diasStr.split(",");
            for (String t : tokens) {
                diasEspecificos.add(t.trim());
            }
            // Transforma abreviaturas a texto completo para la confirmación de éxito ("Lunes, Miércoles y Viernes")
            detalleDiasFrecuencia = convertirDiasANombresCompletos(diasEspecificos);
        } else if (opFrec == 4) {
            intervalo = view.solicitarEntero("> Ingrese el número de días: ");
            tipoIntervalo = "Días";
            detalleDiasFrecuencia = "Cada " + intervalo + " Días";
        } else if (opFrec == 5) {
            intervalo = view.solicitarEntero("> Ingrese el número de semanas: ");
            tipoIntervalo = "Semanas";
            detalleDiasFrecuencia = "Cada " + intervalo + " Semanas";
        } else if (opFrec == 6) {
            intervalo = view.solicitarEntero("> Ingrese el número de meses: ");
            tipoIntervalo = "Meses";
            detalleDiasFrecuencia = "Cada " + intervalo + " Meses";
        } else if (opFrec == 1) {
            detalleDiasFrecuencia = "Cada día";
        } else if (opFrec == 2) {
            detalleDiasFrecuencia = "Cada dos días";
        }

        // 5. Frecuencia del Día
        view.mostrarFrecuenciasDia();
        int opDia = view.solicitarEntero("Seleccione una opción (1-3): ");
        Enums.TomasPorDia tomasPorDia = Enums.TomasPorDia.UNA_VEZ_AL_DIA;
        int numTomas = 1;
        if (opDia == 2) { tomasPorDia = Enums.TomasPorDia.DOS_VECES_AL_DIA; numTomas = 2; }
        else if (opDia == 3) { tomasPorDia = Enums.TomasPorDia.TRES_VECES_AL_DIA; numTomas = 3; }

        // 6. Configuración de Horarios
        System.out.println("6. Configuración de Horarios (Formato 24h):");
        List<LocalTime> horarios = new ArrayList<>();
        for (int i = 1; i <= numTomas; i++) {
            String horaStr = view.solicitarTexto("> Ingrese la hora para la Toma " + i + " (HH:MM): ");
            try {
                horarios.add(LocalTime.parse(horaStr));
            } catch (Exception e) {
                horarios.add(LocalTime.of(8, 0)); // Respaldo por si hay error de formato
            }
        }

        // 7. Dosis
        System.out.println("7. Dosis por toma:");
        String dosis = view.solicitarTexto("> Ingrese la cantidad a tomar en cada ocasión (ej: 1 pastilla, 5ml): ");

        // Generar ID incremental
        String nuevoId = String.format("%03d", perfilActual.getMisMedicamentos().size() + 1);
        Medicamento nuevoMedicamento;

        if (opFrec == 1 || opFrec == 2) {
            boolean cadaDosDias = (opFrec == 2);
            nuevoMedicamento = new MedicamentoDiario(nuevoId, nombre, presentacion, dosis, inventario, 0, tomasPorDia, horarios, cadaDosDias);
        } 
        else if (opFrec == 3) {
            List<String> nombresCompletosLista = mappearListaNombresCompletos(diasEspecificos);
            nuevoMedicamento = new MedicamentoDiasEspecificos(nuevoId, nombre, presentacion, dosis, inventario, 0, tomasPorDia, horarios, nombresCompletosLista);
        } 
        else {
            nuevoMedicamento = new MedicamentoTomaPersonalizada(nuevoId, nombre, presentacion, dosis, inventario, 0, tomasPorDia, horarios, intervalo, tipoIntervalo, LocalDate.now());
        }

        // Se guarda en la lista del Perfil
        perfilActual.getMisMedicamentos().add(nuevoMedicamento);

        // Concatenar las horas de forma elegante ("08:00 y 20:00")
        StringBuilder horasConcat = new StringBuilder();
        for (LocalTime t : horarios) { horasConcat.append(t).append(" y "); }
        String horasStrFinal = horasConcat.substring(0, horasConcat.length() - 3);

        // Envía los datos listos a la vista para renderizar la confirmación de éxito
        view.mostrarExitoRegistro(nuevoMedicamento, detalleDiasFrecuencia + " a las " + horasStrFinal);

        // Bloque de consulta de Gemini AI (se deja el hook de respuesta)
        String respuestaGemini = view.consultarGeminiAI();
        if (respuestaGemini.equals("S")) {
            llamarConsultarGeminiAI(nombre);
        }

        view.pausarConsola();
    }

    /**
     * Transforma una lista de tokens [L, Mi, V] a un string continuo estructurado "Lunes, Miércoles y Viernes"
     */
    private String convertirDiasANombresCompletos(List<String> diasAbreviados) {
        List<String> nombres = mappearListaNombresCompletos(diasAbreviados);
        
        if (nombres.isEmpty()) return "Días no especificados";
        if (nombres.size() == 1) return nombres.get(0);
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < nombres.size(); i++) {
            if (i == nombres.size() - 1) {
                sb.append(" y ").append(nombres.get(i));
            } else if (i == 0) {
                sb.append(nombres.get(i));
            } else {
                sb.append(", ").append(nombres.get(i));
            }
        }
        return sb.toString();
    }

    /**
     * Mapea abreviaturas individuales en su equivalente nominal completo en español.
     */
    private List<String> mappearListaNombresCompletos(List<String> diasAbreviados) {
        List<String> nombresCompletos = new ArrayList<>();
        for (String dia : diasAbreviados) {
            switch (dia.toUpperCase()) {
                case "L": nombresCompletos.add("Lunes"); break;
                case "M": nombresCompletos.add("Martes"); break;
                case "MI": nombresCompletos.add("Miércoles"); break;
                case "J": nombresCompletos.add("Jueves"); break;
                case "V": nombresCompletos.add("Viernes"); break;
                case "S": nombresCompletos.add("Sábado"); break;
                case "D": nombresCompletos.add("Domingo"); break;
                default: nombresCompletos.add(dia); break; 
            }
        }
        return nombresCompletos;
    }

    /**
     * BLOQUE DE CONFIGURACIÓN VACÍO PARA LA CONEXIÓN DE GEMINI AI (A COMPLETAR AL FINAL)
     */
    private void llamarConsultarGeminiAI(String nombreMedicamento) {
        view.mostrarMensaje("Conectando con Gemini AI... Por favor, espere.");
        view.mostrarMensaje("======================================================================");
        view.mostrarMensaje("INFORMACIÓN DEL MEDICAMENTO (VÍA GEMINI AI)");
        view.mostrarMensaje("======================================================================");
        view.mostrarMensaje("[Simulación]: Aquí se desplegará el resumen de la API para " + nombreMedicamento);
        view.mostrarMensaje("======================================================================");
    }
    private void ejecutarEliminarMedicina() {
        ArrayList<Medicamento> medicinas = perfilActual.getMisMedicamentos();
        
        if (medicinas.isEmpty()) {
            view.mostrarMensaje("\nNo existen medicamentos registrados para eliminar.");
            view.pausarConsola();
            return;
        }

        // Muestra la lista simplificada
        view.mostrarTablaSimplificadaEliminar(medicinas);
        String idBuscar = view.solicitarTexto("> Ingrese el ID del medicamento que desea eliminar: ");

        // Buscamos el objeto coincidente
        Medicamento medicinaEncontrada = null;
        for (Medicamento m : medicinas) {
            if (m.getIdMedicamento().equals(idBuscar)) {
                medicinaEncontrada = m;
                break;
            }
        }

        if (medicinaEncontrada != null) {
            // Solicita confirmación S/N pasándole el objeto
            String confirmacion = view.confirmarEliminacionPasos(medicinaEncontrada);
            
            if (confirmacion.equals("S")) {
                view.mostrarMensaje("Eliminando registro...");
                medicinas.remove(medicinaEncontrada); // Se elimina del modelo
                view.mostrarMensaje("¡Éxito! El medicamento \"" + medicinaEncontrada.getNombre() + "\" ha sido removido del sistema.");
            } else {
                view.mostrarMensaje("Eliminación cancelada. El medicamento permanece intacto.");
            }
        } else {
            view.mostrarMensaje("Error: No se encontró ningún medicamento con el ID ingresado.");
        }

        System.out.println("======================================================================");
        view.pausarConsola();
    }
    private void ejecutarRegistrarToma() {
        ArrayList<Medicamento> medicinas = perfilActual.getMisMedicamentos();

        if (medicinas.isEmpty()) {
            view.mostrarMensaje("\nNo existen medicamentos en el sistema para registrar tomas.");
            view.pausarConsola();
            return;
        }

        // 1. Mostrar listado de medicamentos disponibles
        view.mostrarTablaRegistrarToma(medicinas);
        String idBuscar = view.solicitarTexto("> Ingrese el ID del medicamento que acaba de tomar: ");

        // 2. Buscar el medicamento
        Medicamento mEncontrado = null;
        for (Medicamento m : medicinas) {
            if (m.getIdMedicamento().equals(idBuscar)) {
                mEncontrado = m;
                break;
            }
        }

        if (mEncontrado == null) {
            view.mostrarMensaje("Error: No se encontró ningún medicamento con el ID ingresado.");
            System.out.println("======================================================================");
            view.pausarConsola();
            return;
        }

        // Validar si hay stock suficiente antes de simular la toma
        if (mEncontrado.getStock() <= 0) {
            view.mostrarMensaje("Alerta: No se puede registrar la toma porque el stock actual es 0.");
            System.out.println("======================================================================");
            view.pausarConsola();
            return;
        }

        // 3. Captura y formato de Tiempo del Sistema (Utilizando 2026 como base)
        java.time.LocalDateTime ahora = java.time.LocalDateTime.now();
        java.time.format.DateTimeFormatter formatoFecha = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
        java.time.format.DateTimeFormatter formatoHora = java.time.format.DateTimeFormatter.ofPattern("HH:mm");

        String fechaStr = ahora.format(formatoFecha);
        String horaStr = ahora.format(formatoHora);

        String opConfirmar = view.confirmarTiempoSistema(mEncontrado.getNombre(), mEncontrado.getDosis(), fechaStr, horaStr);
        boolean manualSuccess = true;

        if (opConfirmar.equals("N")) {
            fechaStr = view.solicitarTexto("> Ingrese la fecha de la toma (DD/MM/AAAA): ");
            horaStr = view.solicitarTexto("> Ingrese la hora de la toma (HH:MM): ");
        }

        // 4. Actualización del Inventario (Deducción del Stock)
        mEncontrado.setStock(mEncontrado.getStock() - 1);

        // 5. Imprimir éxito de la operación
        if (opConfirmar.equals("S")) {
            view.mostrarMensaje("Guardando registro en el historial...");
            view.mostrarMensaje("Actualizando inventario de la medicina...");
            view.mostrarMensaje("¡Éxito! Toma registrada correctamente.");
        } else {
            view.mostrarMensaje("¡Éxito! Toma registrada manualmente de forma correcta.");
        }

        view.mostrarMensaje("-> Detalles: " + mEncontrado.getNombre() + " tomado el " + fechaStr + " a las " + horaStr + ".");
        view.mostrarMensaje("-> Nuevo stock disponible: " + mEncontrado.getStock() + " unidades.");
        System.out.println("======================================================================");
        
        view.pausarConsola();
    }
    private void ejecutarRecargaMedicina() {
        ArrayList<Medicamento> medicinas = perfilActual.getMisMedicamentos();

        if (medicinas.isEmpty()) {
            view.mostrarMensaje("\nNo existen medicamentos en el sistema para realizar recargas.");
            view.pausarConsola();
            return;
        }

        // 1. Mostrar tabla de inventario actual
        view.mostrarTablaRecargaInventario(medicinas);
        String idBuscar = view.solicitarTexto("> Ingrese el ID del medicamento que desea recargar: ");

        // 2. Buscar el medicamento correspondiente
        Medicamento mEncontrado = null;
        for (Medicamento m : medicinas) {
            if (m.getIdMedicamento().equals(idBuscar)) {
                mEncontrado = m;
                break;
            }
        }

        if (mEncontrado == null) {
            view.mostrarMensaje("Error: No se encontró ningún medicamento con el ID ingresado.");
            System.out.println("======================================================================");
            view.pausarConsola();
            return;
        }

        // 3. Solicitar cantidad a agregar (Aquí se hace la ÚNICA lectura en consola)
        int cantidadAgregar = view.solicitarEntero("> Ingrese la cantidad de unidades que va a agregar: ");
        if (cantidadAgregar <= 0) {
            view.mostrarMensaje("Error: La cantidad a agregar debe ser mayor a 0.");
            System.out.println("======================================================================");
            view.pausarConsola();
            return;
        }

        // 4. Confirmación de la acción (La vista ahora solo pregunta S/N)
        String opConfirmar = view.confirmarRecargaStock(mEncontrado.getNombre(), mEncontrado.getStock(), cantidadAgregar);

        if (opConfirmar.equals("S")) {
            view.mostrarMensaje("Actualizando inventario del sistema...");
            view.mostrarMensaje("Registrando en el historial de recargas... ");
            
            int nuevoStock = mEncontrado.getStock() + cantidadAgregar;
            mEncontrado.setStock(nuevoStock);

            ec.edu.espol.proyecto.model.Recarga nuevaRecarga = new ec.edu.espol.proyecto.model.Recarga(
                mEncontrado.getIdMedicamento(), 
                mEncontrado.getNombre(), 
                cantidadAgregar
            );
            perfilActual.getHistorialRecargas().add(nuevaRecarga); 

            view.mostrarMensaje("¡Éxito! Inventario actualizado correctamente.");
            view.mostrarMensaje("-> Detalles: Se agregaron " + cantidadAgregar + " unidades a " + mEncontrado.getNombre() + ".");
            view.mostrarMensaje("-> Nuevo stock total disponible: " + nuevoStock + " unidades.");
        } else {
            view.mostrarMensaje("Recarga cancelada. El inventario no ha sufrido modificaciones.");
        }

        System.out.println("======================================================================");
        view.pausarConsola();
    }
    private void ejecutarConfigurarRecordatorio() {
        ArrayList<Medicamento> medicinas = perfilActual.getMisMedicamentos();

        if (medicinas.isEmpty()) {
            view.mostrarMensaje("\nNo existen medicamentos en el sistema para configurar alertas.");
            view.pausarConsola();
            return;
        }

        // 1. Mostrar tabla de configuración actual de alertas
        view.mostrarTablaRecordatorioUmbral(medicinas);
        String idBuscar = view.solicitarTexto("> Ingrese el ID del medicamento para configurar el recordatorio: ");

        // 2. Buscar el medicamento correspondiente
        Medicamento mEncontrado = null;
        for (Medicamento m : medicinas) {
            if (m.getIdMedicamento().equals(idBuscar)) {
                mEncontrado = m;
                break;
            }
        }

        if (mEncontrado == null) {
            view.mostrarMensaje("Error: No se encontró ningún medicamento con el ID ingresado.");
            System.out.println("======================================================================");
            view.pausarConsola();
            return;
        }

        // 3. Solicitar la cantidad umbral
        int umbralNuevo = view.solicitarEntero("> Ingrese la cantidad mínima (umbral) para activar la alerta: ");
        if (umbralNuevo < 0) {
            view.mostrarMensaje("Error: El umbral no puede ser una cantidad negativa.");
            System.out.println("======================================================================");
            view.pausarConsola();
            return;
        }

        // 4. Confirmación de la alerta (La vista pregunta S/N)
        String opConfirmar = view.confirmarConfiguracionUmbral(mEncontrado.getNombre(), mEncontrado.getStock(), umbralNuevo);

        if (opConfirmar.equals("S")) {
            view.mostrarMensaje("Guardando configuración...");
            
            // Mutación del Modelo: Se actualiza el atributo del objeto
            mEncontrado.setCantidadUmbral(umbralNuevo);

            view.mostrarMensaje("¡Éxito! Recordatorio configurado correctamente.");
            view.mostrarMensaje("-> Detalles: " + mEncontrado.getNombre() + " activará una alerta cuando su stock sea <= " + umbralNuevo + " unidades.");
        } else {
            view.mostrarMensaje("Configuración cancelada. No se modificó el umbral de alerta.");
        }

        System.out.println("======================================================================");
        view.pausarConsola();
    }
}