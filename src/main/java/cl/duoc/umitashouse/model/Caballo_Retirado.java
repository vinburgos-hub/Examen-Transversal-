package cl.duoc.umitashouse.model;

import java.time.LocalDate;

public abstract class Caballo_Retirado implements ICaballo{
    protected String id;
    protected String nombre;
    protected int edad;
    protected double peso;
    protected LocalDate fecha_ingreso;
    protected String estado_salud;

    private Cuidador cuidador;
    private String estado = "En cuarentena";

    public Cuidador getCuidador() { return cuidador; }

    public void setCuidador(Cuidador nuevoCuidador) {
        if (this.cuidador == nuevoCuidador) {
            return;
        }
        if (this.cuidador != null) {
            this.cuidador.removerCaballo(this);
        }
        this.cuidador = nuevoCuidador;
        if (this.cuidador != null) {
            this.cuidador.agregarCaballo(this);
        }
    }

    public double getCostoMensual() {
        double costoBase = calcularCostoMensual();
        if (cuidador != null && cuidador.getCantidadCaballos() >= 3) {
            return costoBase * 0.90; // Descuento del 10 %
        }
        return costoBase;
    }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public abstract String getTipo();

    public Caballo_Retirado() {
    }

    public Caballo_Retirado(String id,String nombre, int edad, double peso, LocalDate fecha_ingreso, String estado_salud) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.fecha_ingreso = fecha_ingreso;
        this.estado_salud = estado_salud;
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

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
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



    @Override
    public String registrarControlVeterinario(int nuevoPeso, String vacunasDesparasitacion, boolean aptoParaRutina) {
        if (nuevoPeso <= 0) {
            throw new IllegalArgumentException("El nuevo peso debe ser mayor a 0.");
        }
        this.peso = nuevoPeso;
        String evaluacion = aptoParaRutina ? "Apto para rutina" : "Requiere reposo";
        this.estado_salud = "Control: " + vacunasDesparasitacion + " (" + evaluacion + ")";
        return "Control registrado para " + this.nombre + " -> " + this.estado_salud;
    }

}
