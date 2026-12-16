package cl.duoc.umitashouse.model;

import java.time.LocalDate;

public class Caballo_Cria extends Caballo_Retirado {

    protected String pedigriCertificado;  // Lista: Grado 1, Grado 2, Nacional
    protected int numeroCriasRegistradas;

    @Override
    public String getTipo() { return "CRIA"; }

    public Caballo_Cria() {
    }

    public Caballo_Cria(String id,String nombre, int edad, double peso, LocalDate fecha_ingreso, String estado_salud, String pedigriCertificado, int numeroCriasRegistradas) {
        super(id, nombre, edad, peso, fecha_ingreso, estado_salud);
        setPedigriCertificado(pedigriCertificado);
        setNumeroCriasRegistradas(numeroCriasRegistradas);
    }

    public String getPedigriCertificado() {
        return pedigriCertificado;
    }

    public void setPedigriCertificado(String pedigriCertificado) {
        if (!pedigriCertificado.equals("Grado 1") && !pedigriCertificado.equals("Grado 2") && !pedigriCertificado.equals("Nacional")) {
            throw new IllegalArgumentException("Pedigrí inválido (Grado 1 / Grado 2 / Nacional).");
        }
        this.pedigriCertificado = pedigriCertificado;
    }

    public int getNumeroCriasRegistradas() {
        return numeroCriasRegistradas;
    }

    public void setNumeroCriasRegistradas(int numeroCriasRegistradas) {
        if (numeroCriasRegistradas < 0 || numeroCriasRegistradas > 15) {
            throw new IllegalArgumentException("Número de crías debe estar entre 0 y 15.");
        }
        this.numeroCriasRegistradas = numeroCriasRegistradas;
    }

    @Override
    public String toString() {
        return "Caballo_Cria{" +
                "pedigriCertificado='" + pedigriCertificado + '\'' +
                ", numeroCriasRegistradas=" + numeroCriasRegistradas +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", peso=" + peso +
                ", fecha_ingreso=" + fecha_ingreso +
                ", estado_salud='" + estado_salud + '\'' +
                '}';
    }

    @Override
    public double calcularCostoMensual() {
        double bono = pedigriCertificado.equals("Grado 1") ? 30000.0 : 0.0;
        return TARIFA_BASE + 60000.0 + bono;
    }

}
