package cl.llanquihuetour.model;

public class ColaboradorExterno extends RecursoAgencia implements Registrable {

    private String servicioPrestado;
    private String empresa;

    public ColaboradorExterno(String nombre, String servicioPrestado, String empresa) {
        super(nombre);

        if (servicioPrestado == null || servicioPrestado.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El servicio prestado no puede estar vacío.");
        }

        if (empresa == null || empresa.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La empresa no puede estar vacía.");
        }

        this.servicioPrestado = servicioPrestado.trim();
        this.empresa = empresa.trim();
    }

    @Override
    public String mostrarResumen() {
        return toString();
    }

    @Override
    public String toString() {
        return "Colaborador externo: " + getNombre()
                + "\nServicio prestado: " + servicioPrestado
                + "\nEmpresa: " + empresa;
    }
}