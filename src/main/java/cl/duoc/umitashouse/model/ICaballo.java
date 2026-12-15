package cl.duoc.umitashouse.model;

public interface ICaballo {

    double TARIFA_BASE = 250000.0;

    double calcularCostoMensual();

    String registrarControlVeterinario(int nuevoPeso, String registroVacunasDesparasitacion, boolean aptoParaRutina);

}
