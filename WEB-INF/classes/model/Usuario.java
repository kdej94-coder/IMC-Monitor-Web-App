package model;

/**
 * Clase Usuario (POJO) - Representa un usuario del sistema.
 * Forma parte del MODELO en la arquitectura MVC.
 */
public class Usuario {
    private int id;
    private String nombreCompleto;
    private String username;
    private String password;
    private int edad;
    private String sexo;
    private double estatura;

    public Usuario() {}

    public Usuario(String nombreCompleto, String username, String password, int edad, String sexo, double estatura) {
        this.nombreCompleto = nombreCompleto;
        this.username = username;
        this.password = password;
        this.edad = edad;
        this.sexo = sexo;
        this.estatura = estatura;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public double getEstatura() { return estatura; }
    public void setEstatura(double estatura) { this.estatura = estatura; }
}
