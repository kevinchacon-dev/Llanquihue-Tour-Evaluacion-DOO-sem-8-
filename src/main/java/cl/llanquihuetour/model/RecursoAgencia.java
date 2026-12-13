package cl.llanquihuetour.model;

public abstract class RecursoAgencia {

    private String nombre;

    public RecursoAgencia(String nombre) {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre no puede estar vacío.");
        }

        this.nombre = nombre.trim();
    }

    public String getNombre() {
        return nombre;
    }
}
