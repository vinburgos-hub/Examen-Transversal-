package cl.duoc.umitashouse.model;

import java.time.LocalDate;

public class Caballo_Retiro_Pasivo extends Caballo_Retirado{
    private String nivelMovilidad;
    private boolean requiereMedicacion;

    @Override
    public String getTipo() { return "RETIRO_PASIVO"; }

    public Caballo_Retiro_Pasivo() {
    }

    public Caballo_Retiro_Pasivo(String id,String nombre, int edad, double peso, LocalDate fecha_ingreso, String estado_salud, String nivelMovilidad, boolean requiereMedicacion) {
        super(id, nombre, edad, peso, fecha_ingreso, estado_salud);
        setNivelMovilidad(nivelMovilidad);
        setRequiereMedicacion(requiereMedicacion);
    }

    public String getNivelMovilidad() {
        return nivelMovilidad;
    }

    public void setNivelMovilidad(String nivelMovilidad) {
        if (!nivelMovilidad.equals("Normal") && !nivelMovilidad.equals("Asistida") && !nivelMovilidad.equals("Reducida")) {
            throw new IllegalArgumentException("Movilidad inválida (Normal / Asistida / Reducida).");
        }
        this.nivelMovilidad = nivelMovilidad;
    }

    public boolean isRequiereMedicacion() {
        return requiereMedicacion;
    }

    public void setRequiereMedicacion(boolean requiereMedicacion) {
        this.requiereMedicacion = requiereMedicacion;
    }

    @Override
    public double calcularCostoMensual() {
        double recargoMed = requiereMedicacion ? 80000.0 : 0.0;
        double recargoMov = nivelMovilidad.equals("Reducida") ? 40000.0 : 0.0;
        return TARIFA_BASE + recargoMed + recargoMov;
    }
}
