import clases.Equipo;
import clases.TorneoCounter;
import clases.TorneoMoba;
import clases.TorneoValorant;
import control.ControlEquipo;
import control.ControlTorneoCounter;
import control.ControlTorneoMoba;
import control.ControlTorneoValorant;

import javax.swing.*;
import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;


public class Main {
    public static void main(String[] args) throws ParseException {

        JFrame ventana = new JFrame("Gestion de Torneos");
        CardLayout cardLayout = new CardLayout();
        JPanel panel = new JPanel(cardLayout);

        gui.SwingMenuPrincipal SMP = new gui.SwingMenuPrincipal(ventana,cardLayout,panel);
        gui.Equipo.SwingMenuEquipo SME = new gui.Equipo.SwingMenuEquipo(cardLayout,panel,ventana);
        gui.Torneo.SwingMenuTorneo SMT = new gui.Torneo.SwingMenuTorneo(cardLayout,panel,ventana);
        gui.Eventos SE = new gui.Eventos(cardLayout,panel,ventana);

        gui.Torneo.SwingBuscarTorneo SBT = new gui.Torneo.SwingBuscarTorneo(cardLayout,panel,ventana);
        gui.Torneo.SwingCrearTorneo SCT = new gui.Torneo.SwingCrearTorneo(cardLayout,panel,ventana);
        gui.Torneo.SwingVerBracket SVB = new gui.Torneo.SwingVerBracket(cardLayout,panel,ventana);
        gui.Torneo.SwingModificarTorneo SMoT = new gui.Torneo.SwingModificarTorneo(cardLayout,panel,ventana);


        gui.Equipo.SwingBuscarEquipo SBE = new gui.Equipo.SwingBuscarEquipo(cardLayout,panel,ventana);
        gui.Equipo.SwingNuevoEquipo SNE = new gui.Equipo.SwingNuevoEquipo(cardLayout,panel,ventana);
        gui.Equipo.SwingRegistrarATorneo SRE = new gui.Equipo.SwingRegistrarATorneo(cardLayout,panel,ventana);


        panel.add(SMP.getPanelSMenuPrincipal(),"Menu Principal");
        panel.add(SME.getPanelMenuEquipo(),"equipo");
        panel.add(SMT.getPanelMenuTorneo(),"torneo");
        panel.add(SE.getPanelProximosEventos(),"eventos");

        panel.add(SBT.getPanelBuscarTorneo(),"buscarTorneo");
        panel.add(SCT.getPanelCrearTorneo(),"crearTorneo");
        panel.add(SVB.getPanelVerBracket(),"verBracket");
        panel.add(SMoT.getPanelModificarTorneo(),"modificarTorneo");

        panel.add(SBE.getPanelBuscarEquipo(),"buscarEquipo");
        panel.add(SNE.getPanelNuevoEquipo(),"nuevoEquipo");
        panel.add(SRE.getPanelRegistrarATorneo(),"registrarATorneo");

        ventana.setContentPane(panel);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(500,400);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);


    }
}
