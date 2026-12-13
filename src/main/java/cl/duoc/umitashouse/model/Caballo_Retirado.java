package cl.duoc.umitashouse.model;

import java.time.LocalDate;

public abstract class Caballo_Retirado {
    protected String nombre;
    protected int edad;
    protected int peso;
    protected LocalDate fecha_ingreso;
    protected String estado_salud;

    public Caballo_Retirado() {
    }

    public Caballo_Retirado(String nombre, int edad, int peso, LocalDate fecha_ingreso, String estado_salud) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.fecha_ingreso = fecha_ingreso;
        this.estado_salud = estado_salud;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public LocalDate getFecha_ingreso() {
        return fecha_ingreso;
    }

    public void setFecha_ingreso(LocalDate fecha_ingreso) {
        this.fecha_ingreso = fecha_ingreso;
    }

    public String getEstado_salud() {
        return estado_salud;
    }

    public void setEstado_salud(String estado_salud) {
        this.estado_salud = estado_salud;
    }

    @Override
    public String toString() {
        return "Caballo_Retirado{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", peso=" + peso +
                ", fecha_ingreso=" + fecha_ingreso +
                ", estado_salud='" + estado_salud + '\'' +
                '}';
    }
}
