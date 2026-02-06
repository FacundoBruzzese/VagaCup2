package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SwingMenuPrincipal {
    private JButton equipoButton;
    private JButton torneoButton;
    private JPanel panelSMenuPrincipal;
    private JButton eventoButton;

    public SwingMenuPrincipal(JFrame ventana, CardLayout cardLayout, JPanel cardPanel) {
        equipoButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "equipo");
                ventana.setSize(500,400);
                ventana.setLocationRelativeTo(null);
            }
        });
        eventoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "eventos");
                ventana.setSize(600,720);
                ventana.setLocationRelativeTo(null);
            }
        });
        torneoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "torneo");
                ventana.setSize(500,400);
                ventana.setLocationRelativeTo(null);
            }
        });

    }

    public JPanel getPanelSMenuPrincipal() {
        return panelSMenuPrincipal;
    }
}
