package cl.duoc.umitashouse.model;

public class Cuidador {

    public static final int MAX_CABALLOS = 4; // máximo por turno

    private String rut;
    private String nombre;
    private String turno;
    private int caballosAsignados;

    public Cuidador(String rut, String nombre, String turno) {
        this.rut = rut;
        this.nombre = nombre;
        this.turno = turno;
        this.caballosAsignados = 0;
    }

    public String getRut() { return rut; }
    public void setRut(String rut) { this.rut = rut; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }

    public int getCaballosAsignados() { return caballosAsignados; }

    public boolean puedeRecibirCaballo() {
        return caballosAsignados < MAX_CABALLOS;
    }

    public boolean asignarCaballo() {
        if (!puedeRecibirCaballo()) {
            return false;
        }
        caballosAsignados++;
        return true;
    }

    @Override
    public String toString() {
        return nombre + " (" + rut + ")";
    }
}