package gui.Equipo;

import control.ControlEquipo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SwingNuevoEquipo {
    private JPanel panelNuevoEquipo;
    private JButton agregarButton;
    private JButton limpiarButton;
    private JButton regresarButton;
    private JTextField textNombre;
    private JTextField textResponsable;
    private JTextField textVictorias;
    private JTextField textDerrotas;
    private JTextField textJugador1;
    private JTextField textJugador2;
    private JTextField textJugador4;
    private JTextField textJugador5;
    private JTextField textJugador3;

    public SwingNuevoEquipo(CardLayout cardLayout, JPanel cardPanel, JFrame ventana) {

        ImageIcon back = new ImageIcon("src\\img\\back.png");
        Image backSize = back.getImage().getScaledInstance(15, 15, Image.SCALE_SMOOTH);
        ImageIcon backSizeIcon = new ImageIcon(backSize);
        regresarButton.setIcon(backSizeIcon);
        regresarButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        regresarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "equipo");
                ventana.setSize(500,400);
                ventana.setLocationRelativeTo(null);
            }
        });

        agregarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {
                    String nombre = textNombre.getText();
                    String responsable = textResponsable.getText();
                    int victorias = Integer.parseInt(textVictorias.getText());
                    int derrotas = Integer.parseInt(textDerrotas.getText());
                    String jugador1 = textJugador1.getText();
                    String jugador2 = textJugador2.getText();
                    String jugador3 = textJugador3.getText();
                    String jugador4 = textJugador4.getText();
                    String jugador5 = textJugador5.getText();



                    if (nombre.isEmpty() || responsable.isEmpty() || jugador1.isEmpty() || jugador2.isEmpty() || jugador3.isEmpty() || jugador4.isEmpty() || jugador5.isEmpty()) {
                        JOptionPane.showMessageDialog(panelNuevoEquipo, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                    } else {

                        int confirmar = JOptionPane.showConfirmDialog(panelNuevoEquipo,"Seguro que quiere agregar el equipo?", "Confirmacion", JOptionPane.OK_CANCEL_OPTION);
                        if(confirmar == JOptionPane.OK_OPTION) {
                            System.out.println();
                            System.out.println("---Equipo---");
                            System.out.println(nombre + " " + responsable + " " + victorias + " " + derrotas + " " + jugador1 + " " + jugador2 + " " + jugador3 + " " + jugador4 + " " + jugador5);

                            ControlEquipo controlEquipo = new ControlEquipo();
                            controlEquipo.crearEquipo(
                                    nombre,
                                    responsable,
                                    new String[]{jugador1.trim(), jugador2.trim(), jugador3.trim(), jugador4.trim(), jugador5.trim()},
                                    victorias,
                                    derrotas
                            );

                            textNombre.setText("");
                            textResponsable.setText("");
                            textVictorias.setText("");
                            textDerrotas.setText("");
                            textJugador1.setText("");
                            textJugador2.setText("");
                            textJugador3.setText("");
                            textJugador4.setText("");
                            textJugador5.setText("");

                            JOptionPane.showMessageDialog(panelNuevoEquipo, ("Equipo cargado con exito! Tu ID equipo es " + controlEquipo.idActualEquipo() + "."), "Finalizado", JOptionPane.INFORMATION_MESSAGE);

                        }

                    }

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panelNuevoEquipo, "victorias y derrotas deben ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            }
        });
        limpiarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textNombre.setText("");
                textResponsable.setText("");
                textVictorias.setText("");
                textDerrotas.setText("");
                textJugador1.setText("");
                textJugador2.setText("");
                textJugador3.setText("");
                textJugador4.setText("");
                textJugador5.setText("");
            }
        });
    }

    public JPanel getPanelNuevoEquipo() {
        return panelNuevoEquipo;
    }
}
