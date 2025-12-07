package com.platmo.prueba2.app.model;
import jakarta.persistence.*;

@Entity
public class Nodo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String localizacion;
    private double temperatura;
    private double nivelAgua;
    private double nivelHumedad;
    private boolean operativo;

    public Nodo() {}

    public Nodo(String nombre, String localizacion, double temperatura, double nivelAgua, double nivelHumedad, boolean operativo) {
        this.nombre = nombre;
        this.localizacion = localizacion;
        this.temperatura = temperatura;
        this.nivelAgua = nivelAgua;
        this.nivelHumedad = nivelHumedad;
        this.operativo = operativo;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getLocalizacion() { return localizacion; }
    public void setLocalizacion(String localizacion) { this.localizacion = localizacion; }

    public double getTemperatura() { return temperatura; }
    public void setTemperatura(double temperatura) { this.temperatura = temperatura; }

    public double getNivelAgua() { return nivelAgua; }
    public void setNivelAgua(double nivelAgua) { this.nivelAgua = nivelAgua; }

    public double getNivelHumedad() { return nivelHumedad; }
    public void setNivelHumedad(double nivelHumedad) { this.nivelHumedad = nivelHumedad; }

    public boolean isOperativo() { return operativo; }
    public void setOperativo(boolean operativo) { this.operativo = operativo; }
}
