package cl.llanquihuetour.model;

public class Vehiculo extends RecursoAgencia implements Registrable {

    private String patente;
    private int capacidad;

    public Vehiculo(String nombre, String patente, int capacidad) {
        super(nombre);

        if (patente == null || patente.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La patente no puede estar vacía.");
        }

        if (capacidad <= 0) {
            throw new IllegalArgumentException(
                    "La capacidad debe ser mayor que cero.");
        }

        this.patente = patente.trim();
        this.capacidad = capacidad;
    }

    @Override
    public String mostrarResumen() {
        return toString();
    }

    @Override
    public String toString() {
        return "Vehículo: " + getNombre()
                + "\nPatente: " + patente
                + "\nCapacidad: " + capacidad + " pasajeros";
    }
}