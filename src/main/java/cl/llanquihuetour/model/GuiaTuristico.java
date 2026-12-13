package cl.llanquihuetour.model;

public class GuiaTuristico extends RecursoAgencia implements Registrable {

    private String especialidad;

    public GuiaTuristico(String nombre, String especialidad) {
        super(nombre);

        if (especialidad == null || especialidad.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La especialidad no puede estar vacía.");
        }

        this.especialidad = especialidad;
    }

    @Override
    public String mostrarResumen() {
        return toString();
    }

    @Override
    public String toString() {
        return "Guía turístico: " + getNombre()
                + "\nEspecialidad: " + especialidad;
    }
}