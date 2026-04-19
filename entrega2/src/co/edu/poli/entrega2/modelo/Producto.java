package co.edu.poli.entrega2.modelo;

import java.io.Serializable;

public abstract class Producto implements Serializable{

    private String id;
    private String nombre;
    private double cantidad;
    private String fechaDeRegistro;

    public String agregar() {
        return null;
    }

    public String disminuir() {
        return null;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public String getFechaDeRegistro() {
        return fechaDeRegistro;
    }

    public void setFechaDeRegistro(String fechaDeRegistro) {
        this.fechaDeRegistro = fechaDeRegistro;
    }

	@Override
	public String toString() {
		return "Producto [id=" + id + ", nombre=" + nombre + ", cantidad=" + cantidad + ", fechaDeRegistro="
				+ fechaDeRegistro + "]";
	}
    
}
