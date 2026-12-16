package cl.duoc.umitashouse.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cuidador {
    public static final int MAX_CABALLOS = 4;

    private final String rut;
    private final String nombre;
    private final String telefono;
    private final String especialidad;
    private final String turno;
    private final List<Caballo_Retirado> caballosAsignados = new ArrayList<>();

    public Cuidador(String rut, String nombre, String telefono, String especialidad, String turno) {
        this.rut = rut;
        this.nombre = nombre;
        this.telefono = telefono;
        this.especialidad = especialidad;
        this.turno = turno;
    }

    public String getRut() { return rut; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getEspecialidad() { return especialidad; }
    public String getTurno() { return turno; }

    public List<Caballo_Retirado> getCaballosAsignados() {
        return Collections.unmodifiableList(caballosAsignados);
    }

    public int getCantidadCaballos() {
        return caballosAsignados.size();
    }

    void agregarCaballo(Caballo_Retirado caballo) {
        if (caballo != null && !caballosAsignados.contains(caballo)) {
            if (caballosAsignados.size() >= MAX_CABALLOS) {
                throw new IllegalStateException("El cuidador ya alcanzó el máximo de " + MAX_CABALLOS + " caballos.");
            }
            caballosAsignados.add(caballo);
        }
    }

    void removerCaballo(Caballo_Retirado caballo) {
        caballosAsignados.remove(caballo);
    }

    @Override
    public String toString() {
        return nombre + " (" + rut + ")";
    }
}
