package cl.duoc.umitashouse.model;

import java.time.LocalDate;

public class Caballo_Terapia extends Caballo_Retirado{

    protected String Nivel_docilidad;
    protected int horas_max_ses_diaria;

    @Override
    public String getTipo() { return "TERAPIA"; }

    public Caballo_Terapia() {
    }

    public Caballo_Terapia(String id,String nombre, int edad, double peso, LocalDate fecha_ingreso, String estado_salud, String nivel_docilidad, int horas_max_ses_diaria) {
        super(id,nombre, edad, peso, fecha_ingreso, estado_salud);
        setNivel_docilidad(nivel_docilidad);
        setHoras_max_ses_diaria(horas_max_ses_diaria);
    }

    public String getNivel_docilidad() {
        return Nivel_docilidad;
    }

    public void setNivel_docilidad(String nivel_docilidad) {
        if (!nivel_docilidad.equals("Alto") && !nivel_docilidad.equals("Muy Alto")) {
            throw new IllegalArgumentException("Docilidad inválida (Alto / Muy Alto).");
        }
        Nivel_docilidad = nivel_docilidad;
    }

    public int getHoras_max_ses_diaria() {
        return horas_max_ses_diaria;
    }

    public void setHoras_max_ses_diaria(int horas_max_ses_diaria) {
        if (horas_max_ses_diaria < 1 || horas_max_ses_diaria > 4) {
            throw new IllegalArgumentException("Las horas máximas de sesión diaria deben estar entre 1 y 4.");
        }
        this.horas_max_ses_diaria = horas_max_ses_diaria;
    }

    @Override
    public String toString() {
        return "Caballo_Terapia{" +
                "Nivel_docilidad='" + Nivel_docilidad + '\'' +
                ", horas_max_ses_diaria=" + horas_max_ses_diaria +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", peso=" + peso +
                ", fecha_ingreso=" + fecha_ingreso +
                ", estado_salud='" + estado_salud + '\'' +
                '}';
    }

    @Override
    public double calcularCostoMensual() {
        return TARIFA_BASE - (15000.0 * horas_max_ses_diaria);
    }

}
