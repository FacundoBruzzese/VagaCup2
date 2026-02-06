package gui.Torneo;

import clases.Equipo;
import control.ControlEquipo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class SwingVerBracket {
    private JPanel panelVerBracket;
    private JTextField textPasaRonda;
    private JTextArea textAreaBracket;
    private JButton regresarBoton;
    private JButton crearBracketButton;
    private JButton pasarButton;
    private JButton limpiarButton;
    private JTextField textIDTorneo;
    private String devolucion = "Ronda 1 \n";
    private int ronda;
    private Equipo[][] bracketMain;
    private ArrayList<Equipo[][]> bracket3d;
    private ArrayList<Equipo> listaGanadores = new ArrayList<Equipo>();

    public SwingVerBracket(CardLayout cardLayout, JPanel cardPanel, JFrame ventana) {

        ImageIcon back = new ImageIcon("src\\img\\back.png");
        Image backSize = back.getImage().getScaledInstance(15, 15, Image.SCALE_SMOOTH);
        ImageIcon backSizeIcon = new ImageIcon(backSize);
        regresarBoton.setIcon(backSizeIcon);
        regresarBoton.setAlignmentX(Component.LEFT_ALIGNMENT);

        regresarBoton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, "torneo");
                ventana.setSize(500,400);
                ventana.setLocationRelativeTo(null);
            }
        });

        pasarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try{

                    String pasa = textPasaRonda.getText();

                    textPasaRonda.setText("");

                    if (pasa.isEmpty()) {
                        JOptionPane.showMessageDialog(panelVerBracket, "Todos los campos son obligatorios","Error",JOptionPane.ERROR_MESSAGE);
                    }
                    else {
                        System.out.println("Entro al else " + "-"+listaGanadores.size() +"-"+ bracketMain.length);
                        for (Equipo[] enfrentamiento : bracket3d.get(ronda-1)) {
                            for (Equipo team : enfrentamiento) {
                                if (team.getNombre().equals(pasa)){
                                    listaGanadores.add(team);
                                }
                            }
                        }
                        JOptionPane.showMessageDialog(panelVerBracket,
                                (listaGanadores.getLast().getNombre().equals(pasa) ?
                                        ("El equipo " + listaGanadores.getLast().getNombre() + " pasó de ronda" + ".")
                                        :
                                        ("El equipo ingresado es invalido.")
                                        ), "Finalizado", JOptionPane.INFORMATION_MESSAGE);
                    }

                    if (listaGanadores.size() == bracketMain.length && listaGanadores.size() == 1){
                        devolucion += "\n El equipo ganador del torneo es: " + (bracketMain[0][0].getNombre().equals(pasa) ? bracketMain[0][0].getNombre() : bracketMain[0][1].getNombre()) + "\n";
                        textAreaBracket.setText(devolucion);
                    }
                    else if (listaGanadores.size() == bracketMain.length) {
                        ControlEquipo controlEquipo = new ControlEquipo();
                        bracketMain = controlEquipo.armarBracketLogica(listaGanadores);
                        int x = 1;
                        ronda++;
                        devolucion += "\n Ronda " + ronda + "\n";

                        for (Equipo[] team : bracketMain){
                            devolucion += "Enfrentamiento " + x + ": ";

                            for (int i = 0; i < 2; i++) {
                                devolucion += team[i].getNombre();
                                if (i == 0) {
                                    devolucion += " vs ";
                                }
                                else {
                                    devolucion += "\n";
                                }
                            }
                            x++;
                        }
                        textAreaBracket.setText(devolucion);
                        bracket3d.add(bracketMain);
                        listaGanadores = new ArrayList<Equipo>();


                    }

                }
                catch(NumberFormatException ex){

                    JOptionPane.showMessageDialog(panelVerBracket, "Partido y pasar deben ser números enteros", "Error", JOptionPane.ERROR_MESSAGE);

                }

            }
        });

        limpiarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textIDTorneo.setText("");
                textPasaRonda.setText("");
                textAreaBracket.setText("");
                devolucion = "Ronda 1 \n";
            }
        });
        crearBracketButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{

                    String IDTorneo = textIDTorneo.getText();

                    ControlEquipo controlEquipo = new ControlEquipo();
                    bracketMain = controlEquipo.armarBracket(IDTorneo);
                    bracket3d = new ArrayList<Equipo[][]>();
                    bracket3d.add(bracketMain);
                    int x = 1;

                    for (Equipo[] team : bracketMain){
                        devolucion += "Enfrentamiento " + x + ": ";
                        for (int i = 0; i < 2; i++) {

                            System.out.print(team[i].getNombre());
                            devolucion += team[i].getNombre();
                            if (i == 0) {
                                System.out.print(" vs ");
                                devolucion += " vs ";
                            }
                            else {
                                devolucion += "\n";
                            }
                        }
                        x++;
                    }

                    textAreaBracket.setText(devolucion);
                    textPasaRonda.setText("");
                    ronda = 1;
                    if (IDTorneo.isEmpty()) {
                        JOptionPane.showMessageDialog(panelVerBracket, "Todos los campos son obligatorios","Error",JOptionPane.ERROR_MESSAGE);
                    }

                    else {
                        String juegoSeleccionado = "";


                    }   }

                catch(NumberFormatException ex){

                    JOptionPane.showMessageDialog(panelVerBracket, "Partido y pasar deben ser números enteros", "Error", JOptionPane.ERROR_MESSAGE);


                }
            }
        });
    }

    public JPanel getPanelVerBracket() {
        return panelVerBracket;
    }


}
