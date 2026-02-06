package gui;

import clases.TorneoCounter;
import clases.TorneoMoba;
import clases.TorneoValorant;
import control.ControlTorneoCounter;
import control.ControlTorneoMoba;
import control.ControlTorneoValorant;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;

public class Eventos {
    private JButton regresar;
    private JPanel panelProximosEventos;
    private JTextArea textAreaEventos;
    private JRadioButton leagueOfLegendsRadioButton;
    private JRadioButton dota2RadioButton;
    private JRadioButton valorantRadioButton;
    private JRadioButton counterStrike2RadioButton;
    private JButton verButton;
    private JButton limpiarButton;
    private ButtonGroup buttonGroup;

    public Eventos(CardLayout cardLayout, JPanel cardPanel, JFrame ventana) {

        buttonGroup  = new ButtonGroup();
        buttonGroup.add(leagueOfLegendsRadioButton);
        buttonGroup.add(dota2RadioButton);
        buttonGroup.add(valorantRadioButton);
        buttonGroup.add(counterStrike2RadioButton);

        ImageIcon back = new ImageIcon("src\\img\\back.png");
        Image backSize = back.getImage().getScaledInstance(15, 15, Image.SCALE_SMOOTH);
        ImageIcon backSizeIcon = new ImageIcon(backSize);
        regresar.setIcon(backSizeIcon);
        regresar.setAlignmentX(Component.LEFT_ALIGNMENT);

        regresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "Menu Principal");
                ventana.setSize(500,400);
                ventana.setLocationRelativeTo(null);
            }
        });

        verButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String juegoSeleccionado = "";
                String devolucion = "";

                if (leagueOfLegendsRadioButton.isSelected()) {
                    juegoSeleccionado = "League of Legends";
                    System.out.println("afuera del bucle de torneomoba lol");

                    ControlTorneoMoba controlTorneoMoba = new ControlTorneoMoba();
                    try {
                        for (TorneoMoba torneo : controlTorneoMoba.recuperarTorneos(juegoSeleccionado)){
                            System.out.println("entro al bucle de torneomoba lol");
                            devolucion +=
                                    "Id torneo: " + torneo.getIdTorneo() + "\n" +
                                            "Nombre: " + torneo.getNombre() + "\n" +
                                            "Organizador: " + torneo.getOrganizador() + "\n" +
                                            "Videojuego: " + torneo.getVideojuego() + "\n" +
                                            "Fecha: " + torneo.getFecha() + "\n" +
                                            "Descripcion: " + torneo.getVideojuego() + "\n" +
                                            "Premios: " + torneo.getPremios() + "\n" +
                                            "Equipos anotados: " + torneo.getEquiposParticipando() + "\n" +
                                            "Oro total: " + torneo.getOroTotal() + "\n" +
                                            "Torretas destruidas: " + torneo.getTorretasDestruidas() + "\n" +
                                            "Inhibidores destruidos: " + torneo.getInhibidoresDestruidos() + "\n" +
                                            "Objetivo mas capturado: " + torneo.getObjetivoMasCapturados() + "\n" +
                                            "------------------------------------------------------------- \n";
                        }
                        System.out.println("al final del for de torneomoba lol");

                    } catch (ParseException ex) {
                        throw new RuntimeException(ex);
                    }


                } else if (dota2RadioButton.isSelected()) {
                    juegoSeleccionado = "Dota";

                    ControlTorneoMoba controlTorneoMoba = new ControlTorneoMoba();

                    try {
                        for (TorneoMoba torneo : controlTorneoMoba.recuperarTorneos(juegoSeleccionado)){
                            devolucion +=
                                    "Id torneo: " + torneo.getIdTorneo() + "\n" +
                                            "Nombre: " + torneo.getNombre() + "\n" +
                                            "Organizador: " + torneo.getOrganizador() + "\n" +
                                            "Videojuego: " + torneo.getVideojuego() + "\n" +
                                            "Fecha: " + torneo.getFecha() + "\n" +
                                            "Descripcion: " + torneo.getVideojuego() + "\n" +
                                            "Premios: " + torneo.getPremios() + "\n" +
                                            "Equipos anotados: " + torneo.getEquiposParticipando() + "\n" +
                                            "Oro total: " + torneo.getOroTotal() + "\n" +
                                            "Torretas destruidas: " + torneo.getTorretasDestruidas() + "\n" +
                                            "Inhibidores destruidos: " + torneo.getInhibidoresDestruidos() + "\n" +
                                            "Objetivo mas capturado: " + torneo.getObjetivoMasCapturados() + "\n" +
                                            "------------------------------------------------------------- \n";

                        }
                    } catch (ParseException ex) {
                        throw new RuntimeException(ex);
                    }

                } else if (valorantRadioButton.isSelected()) {
                    juegoSeleccionado = "Valorant";

                    ControlTorneoValorant controlTorneoValorant = new ControlTorneoValorant();
                    try {
                        for (TorneoValorant torneo : controlTorneoValorant.recuperarTorneos(juegoSeleccionado)){
                            devolucion +=
                                    "Id torneo: " + torneo.getIdTorneo() + "\n" +
                                            "Nombre: " + torneo.getNombre() + "\n" +
                                            "Organizador: " + torneo.getOrganizador() + "\n" +
                                            "Videojuego: " + torneo.getVideojuego() + "\n" +
                                            "Fecha: " + torneo.getFecha() + "\n" +
                                            "Descripcion: " + torneo.getVideojuego() + "\n" +
                                            "Premios: " + torneo.getPremios() + "\n" +
                                            "Equipos anotados: " + torneo.getEquiposParticipando() + "\n" +
                                            "Bajas totales: " + torneo.getBajasTotales() + "\n" +
                                            "Rondas totales: " + torneo.getRondasTotales() + "\n" +
                                            "Arma mas popular: " + torneo.getArmarMasPopular() + "\n" +
                                            "Campeon mas pickeado: " + torneo.getChampMasPickeado() + "\n" +
                                            "------------------------------------------------------------- \n";

                        }
                    } catch (ParseException ex) {
                        throw new RuntimeException(ex);
                    }

                } else if (counterStrike2RadioButton.isSelected()) {
                    juegoSeleccionado = "Counter-Strike";

                    ControlTorneoCounter controlTorneoCounter = new ControlTorneoCounter();
                    try {
                        for (TorneoCounter torneo : controlTorneoCounter.recuperarTorneos(juegoSeleccionado)){
                            devolucion +=
                                    "Id torneo: " + torneo.getIdTorneo() + "\n" +
                                            "Nombre: " + torneo.getNombre() + "\n" +
                                            "Organizador: " + torneo.getOrganizador() + "\n" +
                                            "Videojuego: " + torneo.getVideojuego() + "\n" +
                                            "Fecha: " + torneo.getFecha() + "\n" +
                                            "Descripcion: " + torneo.getVideojuego() + "\n" +
                                            "Premios: " + torneo.getPremios() + "\n" +
                                            "Equipos anotados: " + torneo.getEquiposParticipando() + "\n" +
                                            "Bajas totales: " + torneo.getBajasTotales() + "\n" +
                                            "Rondas totales: " + torneo.getRondasTotales() + "\n" +
                                            "Arma mas popular: " + torneo.getArmarMasPopular() + "\n" +
                                            "Muertes por fuego amigo: " + torneo.getMuertesPorFuegoAmigo() + "\n" +
                                            "------------------------------------------------------------- \n";

                        }
                    } catch (ParseException ex) {
                        throw new RuntimeException(ex);
                    }


                }
                textAreaEventos.setText(devolucion);

            }
        });
        limpiarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textAreaEventos.setText("");
            }
        });
    }

    public JPanel getPanelProximosEventos() {
        return panelProximosEventos;
    }
}
