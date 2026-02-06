package gui.Equipo;

import clases.Equipo;
import control.ControlEquipo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

public class SwingBuscarEquipo {
    private JTextField textIDEquipo;
    private JButton buscarButton;
    private JButton limpiarButton;
    private JButton regresarButton;
    private JPanel panelBuscarEquipo;
    private JTextArea textAreaEquipo;

    public SwingBuscarEquipo(CardLayout cardLayout, JPanel cardPanel, JFrame ventana) {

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
        buscarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String IDEquipo = textIDEquipo.getText();

                if (IDEquipo.isEmpty()) {

                    JOptionPane.showMessageDialog(panelBuscarEquipo, "Debe ingresar el ID del Equipo", "Error", JOptionPane.ERROR_MESSAGE);

                }

                else {
                    ControlEquipo controlEquipo = new ControlEquipo();
                    Equipo equipo = controlEquipo.recuperarEquipo(IDEquipo);
                    textAreaEquipo.setText(
                            "ID equipo: " + equipo.getIdEquipo() + "\n" +
                            "Nombre del equipo: " + equipo.getNombre() + "\n" +
                            "Responsable: " + equipo.getResponsable() + "\n" +
                            "Jugadores: " + Arrays.toString(equipo.getJugadores())
                                    .replace("]", "")
                                    .replace("[", "")
                                    .trim()+ "\n" +
                            "ID torneo: " + equipo.getIdTorneo() + "\n" +
                            "Victorias: " + equipo.getVictorias() + "\n" +
                            "Derrotas: " + equipo.getVictorias()
                    );

                    textIDEquipo.setText("");

                }

            }
        });
        limpiarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textIDEquipo.setText("");
                textAreaEquipo.setText("");
            }
        });
    }

    public JPanel getPanelBuscarEquipo() {
        return panelBuscarEquipo;
    }
}
