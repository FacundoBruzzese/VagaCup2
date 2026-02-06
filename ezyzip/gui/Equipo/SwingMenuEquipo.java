package gui.Equipo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SwingMenuEquipo {
    private JButton nuevoEquipoButton;
    private JButton buscarEquipoButton;
    private JButton regresarButton;
    private JPanel panelMenuEquipo;

    public SwingMenuEquipo(CardLayout cardLayout, JPanel cardPanel, JFrame ventana) {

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
        nuevoEquipoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "nuevoEquipo");
                ventana.setSize(650,650);
                ventana.setLocationRelativeTo(null);
            }
        });
        buscarEquipoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "buscarEquipo");
                ventana.setSize(1080,720);
                ventana.setLocationRelativeTo(null);
            }
        });


    }

    public JPanel getPanelMenuEquipo() {
        return panelMenuEquipo;
    }
}
