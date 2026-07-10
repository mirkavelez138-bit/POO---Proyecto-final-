package ec.edu.espol.proyecto.view;

import ec.edu.espol.proyecto.model.PerfilUsuario;
import java.util.ArrayList;
import java.util.Scanner;

public class MainView {
    private Scanner sc;

    public MainView() {
        this.sc = new Scanner(System.in);
    }

    // Muestra la lista inicial de perfiles disponibles
    public String mostrarMenuPerfiles(ArrayList<PerfilUsuario> perfiles) {
        System.out.println("\nAl iniciar la aplicación se mostrará la lista de perfiles disponibles:");
        if (perfiles.isEmpty()) {
            System.out.println("(No hay perfiles creados)");
        } else {
            for (int i = 0; i < perfiles.size(); i++) {
                System.out.println((i + 1) + ". " + perfiles.get(i).getUserName());
            }
        }
        System.out.println("\nOpciones:");
        System.out.println("a. Crear perfil");
        System.out.println("b. Seleccionar perfil");
        System.out.print("Seleccione una opción: ");
        return sc.nextLine().trim().toLowerCase();
    }

    // Formulario para la opción a. Crear Perfil
    public PerfilUsuario formularioCrearPerfil() {
        System.out.println("\na. Crear Perfil:");
        System.out.print("● Nombre del Usuario: ");
        String nombre = sc.nextLine();
        System.out.print("● Relación: ");
        String relacion = sc.nextLine();
        System.out.print("● Email (se puede dejar en blanco): ");
        String email = sc.nextLine();
        
        return new PerfilUsuario(nombre, relacion, email);
    }

    // Solicita el número de perfil a seleccionar
    public int solicitarIndicePerfil() {
        System.out.print("Solicitar el perfil que desea seleccionar (Ingrese el número): ");
        try {
            return Integer.parseInt(sc.nextLine().trim()) - 1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Muestra las 6 opciones del perfil seleccionado exactamente como pide el PDF
    public int mostrarMenuOpcionesPerfil(String userName) {
        System.out.println("\n--- Menú de Perfil: " + userName + " ---");
        System.out.println("1. Administrar medicamentos");
        System.out.println("2. Administrar médicos");
        System.out.println("3. Administrar citas médicas");
        System.out.println("4. Administrar Actividad Física");
        System.out.println("5. Administrar Notas de salud");
        System.out.println("6. Regresar a seleccionar Perfil");
        System.out.print("Seleccione una opción (1-6): ");
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}