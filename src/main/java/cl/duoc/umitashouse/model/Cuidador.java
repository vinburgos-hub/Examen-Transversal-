package cl.duoc.umitashouse.model;

public class Cuidador {
    public static final int MAX_CABALLOS = 4;

    private final String rut;
    private final String nombre;
    private final String telefono;
    private final String especialidad;
    private final String turno;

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

    @Override
    public String toString() {
        return nombre + " (" + rut + ")";
    }
}
