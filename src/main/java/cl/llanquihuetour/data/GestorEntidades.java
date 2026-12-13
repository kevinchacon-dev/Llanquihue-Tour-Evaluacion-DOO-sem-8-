package cl.llanquihuetour.data;

import cl.llanquihuetour.model.Registrable;
import cl.llanquihuetour.model.GuiaTuristico;
import cl.llanquihuetour.model.Vehiculo;
import cl.llanquihuetour.model.ColaboradorExterno;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class GestorEntidades {

    private final ArrayList<Registrable> entidades;

    public GestorEntidades() {
        entidades = new ArrayList<>();
    }

    public void agregarEntidad(Registrable entidad) {
        entidades.add(entidad);
    }

    public void mostrarEntidades() {

        if (entidades.isEmpty()) {
            JOptionPane.showMessageDialog(
                    null,
                    "No hay entidades registradas.",
                    "Llanquihue Tour",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        StringBuilder resumen = new StringBuilder();

        for (Registrable entidad : entidades) {

            if (entidad instanceof GuiaTuristico) {
                resumen.append("TIPO: GUÍA TURÍSTICO\n");

            } else if (entidad instanceof Vehiculo) {
                resumen.append("TIPO: VEHÍCULO\n");

            } else if (entidad instanceof ColaboradorExterno) {
                resumen.append("TIPO: COLABORADOR EXTERNO\n");
            }

            resumen.append(entidad.mostrarResumen());
            resumen.append("\n\n----------------------------\n\n");
        }

        JOptionPane.showMessageDialog(
                null,
                resumen.toString(),
                "Entidades registradas",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}