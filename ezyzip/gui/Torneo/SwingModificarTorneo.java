package gui.Torneo;

import control.ControlTorneoCounter;
import control.ControlTorneoMoba;
import control.ControlTorneoValorant;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class SwingModificarTorneo {
    private JTextField textModificador;
    private JTextField textNombre;
    private JRadioButton leagueOfLegendsRadioButton;
    private JRadioButton dotaRadioButton;
    private JRadioButton valorantRadioButton;
    private JRadioButton counterStrikeRadioButton;
    private JTextField textOrganizador;
    private JTextField textFecha;
    private JTextField textPremio;
    private JTextField textEstadistica3;
    private JTextField textEstadistica2;
    private JTextField textEstadistica4;
    private JTextArea textAreaReglas;
    private JButton regresarButton;
    private JButton modificarTorneoButton;
    private JButton limpiarButton;
    private JTextField textEstadistica1;
    private JPanel panelModificarTorneo;
    private JLabel Estadistica1;
    private JLabel Estadistica2;
    private JLabel Estadistica3;
    private JLabel Estadistica4;
    private ButtonGroup buttonGroup;


    public SwingModificarTorneo(CardLayout cardLayout, JPanel cardPanel, JFrame ventana) {

        buttonGroup  = new ButtonGroup();
        buttonGroup.add(leagueOfLegendsRadioButton);
        buttonGroup.add(dotaRadioButton);
        buttonGroup.add(valorantRadioButton);
        buttonGroup.add(counterStrikeRadioButton);

        modificarTorneoButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    String torneo = textModificador.getText();
                    String Nombre = textNombre.getText();
                    String Organizador = textOrganizador.getText();
                    String Premio = textPremio.getText();
                    String Fecha = textFecha.getText();
                    String reglasTexto = textAreaReglas.getText().trim();


                    if (Nombre.isEmpty() || Organizador.isEmpty() || Premio.isEmpty() || Fecha.isEmpty() || reglasTexto.isEmpty() || torneo.isEmpty()) {
                        JOptionPane.showMessageDialog(panelModificarTorneo, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                    }

                    else{

                        int confirmar = JOptionPane.showConfirmDialog(panelModificarTorneo,"Seguro que quiere modificar el torneo?", "Confirmacion", JOptionPane.OK_CANCEL_OPTION);
                        if(confirmar == JOptionPane.OK_OPTION) {
                            String estadisticas = "";
                            String juegoSeleccionado = "";
                            if (leagueOfLegendsRadioButton.isSelected()) {
                                juegoSeleccionado = "League of Legends";

                                int Esta1 = Integer.parseInt(textEstadistica1.getText());
                                int Esta2 = Integer.parseInt(textEstadistica2.getText());
                                int Esta3 = Integer.parseInt(textEstadistica3.getText());
                                String Esta4 = textEstadistica4.getText();

                                estadisticas = "Estadísticas:\n" +
                                        "Inhibidores destruidos: " + Esta1 + "\n" +
                                        "Torretas destruidas: " + Esta2 + "\n" +
                                        "Oro total: " + Esta3 + "\n" +
                                        "Objetivo más capturado: " + Esta4 + "\n";

                                ControlTorneoMoba controlTorneoMoba = new ControlTorneoMoba();
                                try {
                                    controlTorneoMoba.actualizarTorneo(
                                            Integer.parseInt(torneo),
                                            Nombre,
                                            Organizador,
                                            juegoSeleccionado,
                                            new SimpleDateFormat("dd-MM-yyyy").parse(Fecha),
                                            reglasTexto,
                                            Premio,
                                            controlTorneoMoba.recuperarTorneo(torneo).getEquiposParticipando(),
                                            Esta1,
                                            Esta2,
                                            Esta3,
                                            Esta4
                                    );
                                } catch (ParseException ex) {
                                    throw new RuntimeException(ex);
                                }

                            } else if (dotaRadioButton.isSelected()) {
                                juegoSeleccionado = "Dota 2";

                                int Esta1 = Integer.parseInt(textEstadistica1.getText());
                                int Esta2 = Integer.parseInt(textEstadistica2.getText());
                                int Esta3 = Integer.parseInt(textEstadistica3.getText());
                                String Esta4 = textEstadistica4.getText();

                                estadisticas = "Estadísticas:\n" +
                                        "Inhibidores destruidos: " + Esta1 + "\n" +
                                        "Torretas destruidas: " + Esta2 + "\n" +
                                        "Oro total: " + Esta3 + "\n" +
                                        "Objetivo más capturado: " + Esta4 + "\n";

                                ControlTorneoMoba controlTorneoMoba = new ControlTorneoMoba();
                                try {
                                    controlTorneoMoba.actualizarTorneo(
                                            Integer.parseInt(torneo),
                                            Nombre,
                                            Organizador,
                                            juegoSeleccionado,
                                            new SimpleDateFormat("dd-MM-yyyy").parse(Fecha),
                                            reglasTexto,
                                            Premio,
                                            controlTorneoMoba.recuperarTorneo(torneo).getEquiposParticipando(),
                                            Esta1,
                                            Esta2,
                                            Esta3,
                                            Esta4
                                    );
                                } catch (ParseException ex) {
                                    throw new RuntimeException(ex);
                                }

                            } else if (valorantRadioButton.isSelected()) {
                                juegoSeleccionado = "Valorant";

                                int Esta1 = Integer.parseInt(textEstadistica1.getText());
                                int Esta2 = Integer.parseInt(textEstadistica2.getText());
                                String Esta3 = textEstadistica3.getText();
                                String Esta4 = textEstadistica4.getText();

                                estadisticas = "Estadísticas:\n" +
                                        "Rondas totales: " + Esta1 + "\n" +
                                        "Bajas totales: " + Esta2 + "\n" +
                                        "Arma más popular: " + Esta3 + "\n" +
                                        "Campeón mas pickeado: " + Esta4 + "\n";

                                ControlTorneoValorant controlTorneoValorant = new ControlTorneoValorant();
                                try {
                                    controlTorneoValorant.actualizarTorneo(
                                            Integer.parseInt(torneo),
                                            Nombre,
                                            Organizador,
                                            juegoSeleccionado,
                                            new SimpleDateFormat("dd-MM-yyyy").parse(Fecha),
                                            reglasTexto,
                                            Premio,
                                            controlTorneoValorant.recuperarTorneo(torneo).getEquiposParticipando(),
                                            Esta1,
                                            Esta2,
                                            Esta3,
                                            Esta4
                                    );
                                } catch (ParseException ex) {
                                    throw new RuntimeException(ex);
                                }

                            } else if (counterStrikeRadioButton.isSelected()) {
                                juegoSeleccionado = "Counter-Strike 2";

                                int Esta1 = Integer.parseInt(textEstadistica1.getText());
                                int Esta2 = Integer.parseInt(textEstadistica2.getText());
                                String Esta3 = textEstadistica3.getText();
                                int Esta4 = Integer.parseInt(textEstadistica4.getText());

                                estadisticas = "Estadísticas:\n" +
                                        "Rondas totales: " + Esta1 + "\n" +
                                        "Bajas totales: " + Esta2 + "\n" +
                                        "Arma más popular: " + Esta3 + "\n" +
                                        "Muertes por fuego amigo: " + Esta4 + "\n";

                                ControlTorneoCounter controlTorneoCounter = new ControlTorneoCounter();
                                try {
                                    controlTorneoCounter.actualizarTorneo(
                                            Integer.parseInt(torneo),
                                            Nombre,
                                            Organizador,
                                            juegoSeleccionado,
                                            new SimpleDateFormat("dd-MM-yyyy").parse(Fecha),
                                            reglasTexto,
                                            Premio,
                                            controlTorneoCounter.recuperarTorneo(torneo).getEquiposParticipando(),
                                            Esta1,
                                            Esta2,
                                            Esta3,
                                            Esta4
                                    );
                                } catch (ParseException ex) {
                                    throw new RuntimeException(ex);
                                }

                            }


                            System.out.println();
                            System.out.println("---Torneo---");
                            System.out.println(Nombre + " " + Organizador + " " + Premio + " " + Fecha + " " + juegoSeleccionado + " " + "\n" + estadisticas + "\n" + "Reglas: " + "\n" + reglasTexto);
                            System.out.println();

                            textModificador.setText("");
                            textNombre.setText("");
                            textOrganizador.setText("");
                            textPremio.setText("");
                            textFecha.setText("");
                            textAreaReglas.setText("");
                            textEstadistica1.setText("");
                            textEstadistica2.setText("");
                            textEstadistica3.setText("");
                            textEstadistica4.setText("");

                        }
                    }

                }

                catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panelModificarTorneo, "Cupos y estadisticas deben ser números enteros.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        limpiarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textModificador.setText("");
                textNombre.setText("");
                textOrganizador.setText("");
                textPremio.setText("");
                textFecha.setText("");
                textAreaReglas.setText("");
                textEstadistica1.setText("");
                textEstadistica2.setText("");
                textEstadistica3.setText("");
                textEstadistica4.setText("");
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
                cardLayout.show(cardPanel, "torneo");
                ventana.setSize(500,400);
                ventana.setLocationRelativeTo(null);
            }
        });

        leagueOfLegendsRadioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Estadistica1.setText("Inhibidores destruidos");
                Estadistica2.setText("Torretas destruidas");
                Estadistica3.setText("Oro total");
                Estadistica4.setText("Objetivo más capturado");

            }
        });
        dotaRadioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Estadistica1.setText("Inhibidores destruidos");
                Estadistica2.setText("Torretas destruidas");
                Estadistica3.setText("Oro total");
                Estadistica4.setText("Objetivo más capturado");

            }
        });
        valorantRadioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Estadistica1.setText("Rondas totales");
                Estadistica2.setText("Bajas totales");
                Estadistica3.setText("Arma más popular");
                Estadistica4.setText("Campeón más pickeado");

            }
        });
        counterStrikeRadioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Estadistica1.setText("Rondas totales");
                Estadistica2.setText("Bajas totales");
                Estadistica3.setText("Arma más popular");
                Estadistica4.setText("Muertes por fuego amigo");


            }
        });


    }

    public JPanel getPanelModificarTorneo() {
        return panelModificarTorneo;
    }
}
