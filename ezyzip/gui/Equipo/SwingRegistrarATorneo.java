package gui.Equipo;

import clases.TorneoMoba;
import control.ControlEquipo;
import control.ControlTorneoCounter;
import control.ControlTorneoMoba;
import control.ControlTorneoValorant;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SwingRegistrarATorneo {
    private JTextField textNombreTorneo;
    private JPanel panelRegistrarATorneo;
    private JButton regresarButton;
    private JButton registrarEquipoButton;
    private JTextField textIDEquipo;
    private JRadioButton leagueOfLegendsRadioButton;
    private JRadioButton dotaRadioButton;
    private JRadioButton valorantRadioButton;
    private JRadioButton counterStrikeRadioButton;
    private ButtonGroup buttonGroup;


    public SwingRegistrarATorneo(CardLayout cardLayout, JPanel cardPanel, JFrame ventana) {

        buttonGroup  = new ButtonGroup();
        buttonGroup.add(leagueOfLegendsRadioButton);
        buttonGroup.add(dotaRadioButton);
        buttonGroup.add(valorantRadioButton);
        buttonGroup.add(counterStrikeRadioButton);

        ImageIcon back = new ImageIcon("src\\img\\back.png");
        Image backSize = back.getImage().getScaledInstance(15, 15, Image.SCALE_SMOOTH);
        ImageIcon backSizeIcon = new ImageIcon(backSize);
        regresarButton.setIcon(backSizeIcon);
        regresarButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        regresarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "torneo");
                ventana.setSize(500,400);
                ventana.setLocationRelativeTo(null);
            }
        });

        registrarEquipoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int confirmar = JOptionPane.showConfirmDialog(panelRegistrarATorneo,"Seguro que quiere agregar el equipo?", "Confirmacion 3", JOptionPane.OK_CANCEL_OPTION);
                if(confirmar == JOptionPane.OK_OPTION) {

                    String idEquipo = textIDEquipo.getText();
                    String nombreTorneo = textNombreTorneo.getText();
                    String juegoSeleccionado = "";

                    ControlEquipo controlEquipo = new ControlEquipo();
                    controlEquipo.asignarTorneo(idEquipo,nombreTorneo);

                    if (leagueOfLegendsRadioButton.isSelected()) {
                        juegoSeleccionado = "League of Legends";
                        ControlTorneoMoba cm = new ControlTorneoMoba();
                        cm.aumentarParticipantes(nombreTorneo);

                    } else if (dotaRadioButton.isSelected()) {
                        juegoSeleccionado = "Dota 2";
                        ControlTorneoMoba cm = new ControlTorneoMoba();
                        cm.aumentarParticipantes(nombreTorneo);

                    } else if (valorantRadioButton.isSelected()) {
                        juegoSeleccionado = "Valorant";
                        ControlTorneoValorant cv = new ControlTorneoValorant();
                        cv.aumentarParticipantes(nombreTorneo);
                    } else if (counterStrikeRadioButton.isSelected()) {
                        juegoSeleccionado = "Counter-Strike 2";
                        ControlTorneoCounter cc = new ControlTorneoCounter();
                        cc.aumentarParticipantes(nombreTorneo);
                    }

                    System.out.println("IDEquipo " + idEquipo + " " + "Nombre torneo " + nombreTorneo + " " + juegoSeleccionado);
                }
            }
        });
    }

    public JPanel getPanelRegistrarATorneo() {
        return panelRegistrarATorneo;
    }
}
