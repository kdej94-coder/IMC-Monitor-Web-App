package model;

/**
 * Clase Medicion (POJO) - Representa una medicion de IMC.
 * Forma parte del MODELO en la arquitectura MVC.
 */
public class Medicion {
    private int id;
    private int usuarioId;
    private double peso;
    private double imc;
    private String categoria;
    private String fecha;

    public Medicion() {}

    public Medicion(int usuarioId, double peso, double imc, String categoria) {
        this.usuarioId = usuarioId;
        this.peso = peso;
        this.imc = imc;
        this.categoria = categoria;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getImc() { return imc; }
    public void setImc(double imc) { this.imc = imc; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
}
