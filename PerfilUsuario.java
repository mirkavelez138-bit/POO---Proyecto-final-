package ec.edu.espol.proyecto.model;

import java.util.ArrayList;

public class PerfilUsuario {
    private static int contadorID = 1;
    private String idPerfil;
    private String userName;
    private String relacion;
    private String email;
    //private ArrayList<Recarga> historialRecargas = new ArrayList<>();
    private ArrayList<Medico> misMedicos = new ArrayList<>();
    private ArrayList<CitaMedica> misCitas = new ArrayList<>();
    private ArrayList<ActividadFisica> misActividades = new ArrayList<>();
    private ArrayList<NotaSalud> misNotasSalud = new ArrayList<>();
    
    // Aquí se declara la lista de medicamentos del perfil (según el diagrama de clases)
    private ArrayList<Medicamento> misMedicamentos;

    public PerfilUsuario(String userName, String relacion, String email) {
        this.idPerfil = String.valueOf(contadorID++);
        this.userName = userName;
        this.relacion = relacion;
        this.email = (email == null || email.trim().isEmpty()) ? "No especificado" : email;
        
        // Inicializamos la lista vacía al crear el perfil
        this.misMedicamentos = new ArrayList<>();
    }

   
    //public ArrayList<Recarga> getHistorialRecargas() {
      //  return historialRecargas;
    //}

    public ArrayList<Medicamento> getMisMedicamentos() {
        return misMedicamentos;
    }
    public ArrayList<Medico> getMisMedicos() { 
        return misMedicos; 
    }
    public ArrayList<CitaMedica> getMisCitas() { 
        return misCitas; 
    }
    public ArrayList<ActividadFisica> getMisActividades() { 
        return misActividades; 
    }
    public ArrayList<NotaSalud> getMisNotasSalud() { 
        return misNotasSalud; 
    }

    // Getters y Setters de los demás atributos
    public String getIdPerfil() { return idPerfil; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getRelacion() { return relacion; }
    public void setRelacion(String relacion) { this.relacion = relacion; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return userName + " (" + relacion + ")";
    }
}