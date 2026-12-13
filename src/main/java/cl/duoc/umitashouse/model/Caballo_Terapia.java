package cl.duoc.umitashouse.model;

import java.time.LocalDate;

public class Caballo_Terapia extends Caballo_Retirado{

    String Nivel_docilidad;
    int horas_max_ses_diaria;

    public Caballo_Terapia() {
    }

    public Caballo_Terapia(String nombre, int edad, int peso, LocalDate fecha_ingreso, String estado_salud, String nivel_docilidad, int horas_max_ses_diaria) {
        super(nombre, edad, peso, fecha_ingreso, estado_salud);
        Nivel_docilidad = nivel_docilidad;
        this.horas_max_ses_diaria = horas_max_ses_diaria;
    }
}
