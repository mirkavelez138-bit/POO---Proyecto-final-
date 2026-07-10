package ec.edu.espol.proyecto.controller;

import ec.edu.espol.proyecto.model.PerfilUsuario;
import ec.edu.espol.proyecto.view.MainView;
import java.util.ArrayList;

public class PerfilController {
    private ArrayList<PerfilUsuario> perfiles;
    private MainView view;
    private PerfilUsuario perfilSeleccionado;

    public PerfilController() {
        this.perfiles = new ArrayList<>();
        this.view = new MainView();
        
        // Perfil inicial de prueba idéntico al documento
        this.perfiles.add(new PerfilUsuario("Gladys Carrillo", "Yo", "gladys@mail.com"));
    }

    public void iniciarModuloPerfiles() {
        boolean salir = false;
        while (!salir) {
            String opcion = view.mostrarMenuPerfiles(perfiles);
            switch (opcion) {
                case "a":
                    PerfilUsuario nuevoPerfil = view.formularioCrearPerfil();
                    perfiles.add(nuevoPerfil);
                    view.mostrarMensaje("¡Perfil creado exitosamente!");
                    break;
                    
                case "b":
                    if (perfiles.isEmpty()) {
                        view.mostrarMensaje("No hay perfiles disponibles. Cree uno primero.");
                        break;
                    }
                    
                    int indice = view.solicitarIndicePerfil();
                    if (indice >= 0 && indice < perfiles.size()) {
                        this.perfilSeleccionado = perfiles.get(indice);
                        
                        // Entramos al menú de opciones de este perfil
                        ejecutarOpcionesPerfil();
                        
                    } else {
                        view.mostrarMensaje("Selección inválida. Intente de nuevo.");
                    }
                    break;
                    
                default:
                    view.mostrarMensaje("Opción no válida. Ingrese 'a' o 'b'.");
                    break;
            }
        }
    }

    private void ejecutarOpcionesPerfil() {
        boolean regresar = false;
        while (!regresar) {
            int opcion = view.mostrarMenuOpcionesPerfil(perfilSeleccionado.getUserName());
            switch (opcion) {
                case 1:
                    // Invocamos modularmente al controlador de medicamentos
                    MedicamentoController medController = new MedicamentoController(perfilSeleccionado);
                    medController.iniciarModuloMedicamentos();
                    break;
                case 2:
                    MedicoController medicoCtrl = new MedicoController(perfilSeleccionado);
                    medicoCtrl.iniciarModuloMedicos();
                    break;
                case 3:
                    CitaController citaCtrl = new CitaController(perfilSeleccionado);
                    citaCtrl.iniciarModuloCitas();
                    break;
                case 4:
                    ActividadController actividadCtrl = new ActividadController(perfilSeleccionado);
                    actividadCtrl.iniciarModuloActividades();break;
                case 5:
                    NotaSaludController notaSaludCtrl = new NotaSaludController(perfilSeleccionado);
                    notaSaludCtrl.iniciarModuloNotas();
                    break;
                case 6:
                    view.mostrarMensaje("Regresando a la selección de perfiles...");
                    regresar = true; 
                    break;
                default:
                    view.mostrarMensaje("Opción inválida. Elija un número entre 1 y 6.");
                    break;
            }
        }
    }

    public PerfilUsuario getPerfilSeleccionado() {
        return perfilSeleccionado;
    }
}