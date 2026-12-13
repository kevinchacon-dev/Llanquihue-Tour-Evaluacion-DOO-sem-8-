package cl.llanquihuetour.ui;

import cl.llanquihuetour.data.GestorEntidades;
import cl.llanquihuetour.model.GuiaTuristico;
import cl.llanquihuetour.model.Vehiculo;
import cl.llanquihuetour.model.ColaboradorExterno;
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        // Gestor de entidades de la Semana 8
        GestorEntidades gestorEntidades = new GestorEntidades();

        String opcion;

        do {
            opcion = JOptionPane.showInputDialog(
                    "LLANQUIHUE TOUR\n\n"
                            + "1. Registrar guía turístico\n"
                            + "2. Registrar vehículo\n"
                            + "3. Registrar colaborador externo\n"
                            + "4. Mostrar entidades registradas\n"
                            + "5. Salir\n\n"
                            + "Seleccione una opción:"
            );

            if (opcion == null) {
                break;
            }

            if (opcion.equals("1")) {

                String nombre = JOptionPane.showInputDialog(
                        "Ingrese el nombre del guía:");

                if (nombre != null) {
                    String especialidad = JOptionPane.showInputDialog(
                            "Ingrese su especialidad:");

                    if (especialidad != null) {
                        try {
                            GuiaTuristico guia =
                                    new GuiaTuristico(nombre, especialidad);

                            gestorEntidades.agregarEntidad(guia);

                            JOptionPane.showMessageDialog(
                                    null, "Guía registrado correctamente.");

                        } catch (IllegalArgumentException e) {
                            JOptionPane.showMessageDialog(
                                    null,
                                    e.getMessage(),
                                    "Datos inválidos",
                                    JOptionPane.WARNING_MESSAGE);
                        }
                    }
                }

            } else if (opcion.equals("2")) {

                String nombre = JOptionPane.showInputDialog(
                        "Ingrese el nombre del vehículo:");

                if (nombre != null) {
                    String patente = JOptionPane.showInputDialog(
                            "Ingrese la patente:");

                    if (patente != null) {
                        String capacidadTexto = JOptionPane.showInputDialog(
                                "Ingrese la capacidad de pasajeros:");

                        if (capacidadTexto != null) {
                            try {
                                int capacidad =
                                        Integer.parseInt(capacidadTexto);

                                Vehiculo vehiculo =
                                        new Vehiculo(nombre, patente, capacidad);

                                gestorEntidades.agregarEntidad(vehiculo);

                                JOptionPane.showMessageDialog(
                                        null, "Vehículo registrado correctamente.");

                            } catch (NumberFormatException e) {
                                JOptionPane.showMessageDialog(
                                        null,
                                        "La capacidad debe ser un número.",
                                        "Dato inválido",
                                        JOptionPane.WARNING_MESSAGE);

                            } catch (IllegalArgumentException e) {
                                JOptionPane.showMessageDialog(
                                        null,
                                        e.getMessage(),
                                        "Datos inválidos",
                                        JOptionPane.WARNING_MESSAGE);
                            }
                        }
                    }
                }

            } else if (opcion.equals("3")) {

                String nombre = JOptionPane.showInputDialog(
                        "Ingrese el nombre del colaborador:");

                if (nombre != null) {
                    String servicio = JOptionPane.showInputDialog(
                            "Ingrese el servicio que presta:");

                    if (servicio != null) {
                        String empresa = JOptionPane.showInputDialog(
                                "Ingrese el nombre de su empresa:");

                        if (empresa != null) {
                            try {
                                ColaboradorExterno colaborador =
                                        new ColaboradorExterno(
                                                nombre, servicio, empresa);

                                gestorEntidades.agregarEntidad(colaborador);

                                JOptionPane.showMessageDialog(
                                        null,
                                        "Colaborador registrado correctamente.");

                            } catch (IllegalArgumentException e) {
                                JOptionPane.showMessageDialog(
                                        null,
                                        e.getMessage(),
                                        "Datos inválidos",
                                        JOptionPane.WARNING_MESSAGE);
                            }
                        }
                    }
                }

            } else if (opcion.equals("4")) {

                gestorEntidades.mostrarEntidades();

            } else if (opcion.equals("5")) {

                JOptionPane.showMessageDialog(
                        null, "Gracias por utilizar Llanquihue Tour.");

            } else {

                JOptionPane.showMessageDialog(
                        null, "Opción no válida. Intente nuevamente.");
            }

        } while (!"5".equals(opcion));
    }
}