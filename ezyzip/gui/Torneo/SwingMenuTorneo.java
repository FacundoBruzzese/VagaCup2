package gui.Torneo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SwingMenuTorneo {
    private JPanel panelMenuTorneo;
    private JButton crearTorneoButton;
    private JButton buscarTorneoButton;
    private JButton regresarButton;
    private JButton registrarATorneoButton;
    private JButton modificarTorneoButton;
    private JButton verBracketButton;

    public SwingMenuTorneo(CardLayout cardLayout, JPanel cardPanel, JFrame ventana) {
        crearTorneoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "crearTorneo");
                ventana.setSize(720,720);
                ventana.setLocationRelativeTo(null);
            }
        });
        buscarTorneoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "buscarTorneo");
                cardLayout.show(cardPanel, "buscarTorneo");
                ventana.setSize(1080,720);
                ventana.setLocationRelativeTo(null);
            }
        });
        registrarATorneoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "registrarATorneo");
                ventana.setSize(600,400);
                ventana.setLocationRelativeTo(null);
            }
        });

        ImageIcon back = new ImageIcon("src\\img\\back.png");
        Image backSize = back.getImage().getScaledInstance(15, 15, Image.SCALE_SMOOTH);
        ImageIcon backSizeIcon = new ImageIcon(backSize);
        regresarButton.setIcon(backSizeIcon);
        regresarButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        regresarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "Menu Principal");
                ventana.setSize(500,400);
                ventana.setLocationRelativeTo(null);
            }
        });
        modificarTorneoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "modificarTorneo");
                ventana.setSize(720,720);
                ventana.setLocationRelativeTo(null);
            }
        });
        verBracketButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "verBracket");
                ventana.setSize(800,720);
                ventana.setLocationRelativeTo(null);
            }
        });
    }

    public JPanel getPanelMenuTorneo() {
        return panelMenuTorneo;
    }
}
