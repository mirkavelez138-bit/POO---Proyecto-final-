package ec.edu.espol.proyecto.main;

import ec.edu.espol.proyecto.controller.PerfilController;

public class Main {
    public static void main(String[] args) {
        PerfilController pfController = new PerfilController();
        pfController.iniciarModuloPerfiles();
    }
}