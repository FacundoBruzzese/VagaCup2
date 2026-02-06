package persistencia;

import clases.TorneoCounter;
import clases.TorneoMoba;
import clases.TorneoValorant;

import java.util.ArrayList;
import java.util.Arrays;

public class PersistenciaTorneo {

    private static final String PATH = "src/persistencia/archivosTxt/torneoGuardados.txt";
    Operaciones operaciones = new Operaciones();

    public ArrayList<String[]> recuperarTorneos(String juego) {
        return  operaciones.recuperarRegistrosJuego(PATH, juego);
    }

    public String[] recuperarTorneo(String nombre) {
        return operaciones.recuperarRegistro(PATH, nombre);
    }

    public void borrarTorneo(String objetivo) {
        operaciones.borrarRegistro(PATH, objetivo);
    }

    public void guardarTorneo(TorneoValorant torneo) {
        operaciones.agregarRegistro(PATH,
                torneo.getIdTorneo() + ";" +
                        torneo.getNombre() + ";" +
                        torneo.getOrganizador() + ";" +
                        torneo.getVideojuego() + ";" +
                        torneo.getFecha() + ";" +
                        torneo.getDescripcion() + ";" +
                        torneo.getPremios() + ";" +
                        torneo.getEquiposParticipando() + ";" +
                        torneo.getBajasTotales() + ";" +
                        torneo.getRondasTotales() + ";" +
                        torneo.getArmarMasPopular() + ";" +
                        torneo.getChampMasPickeado()
        );
    }
    public void guardarTorneo(TorneoCounter torneo) {
        operaciones.agregarRegistro(PATH,
                torneo.getIdTorneo() + ";" +
                        torneo.getNombre() + ";" +
                        torneo.getOrganizador() + ";" +
                        torneo.getVideojuego() + ";" +
                        torneo.getFecha() + ";" +
                        torneo.getDescripcion() + ";" +
                        torneo.getPremios() + ";" +
                        torneo.getEquiposParticipando() + ";" +
                        torneo.getBajasTotales() + ";" +
                        torneo.getRondasTotales() + ";" +
                        torneo.getArmarMasPopular() + ";" +
                        torneo.getMuertesPorFuegoAmigo()
        );
    }
    public void guardarTorneo(TorneoMoba torneo) {
        operaciones.agregarRegistro(PATH,
                torneo.getIdTorneo() + ";" +
                        torneo.getNombre() + ";" +
                        torneo.getOrganizador() + ";" +
                        torneo.getVideojuego() + ";" +
                        torneo.getFecha() + ";" +
                        torneo.getDescripcion() + ";" +
                        torneo.getPremios() + ";" +
                        torneo.getEquiposParticipando() + ";" +
                        torneo.getOroTotal() + ";" +
                        torneo.getTorretasDestruidas() + ";" +
                        torneo.getInhibidoresDestruidos() + ";" +
                        torneo.getObjetivoMasCapturados()
        );
    }

    public void actualizarTorneo(TorneoCounter torneo) {

        operaciones.actualizarRegistro(PATH, String.valueOf(torneo.getNombre()),
                (
                torneo.getIdTorneo() + ";" +
                torneo.getNombre() + ";" +
                torneo.getOrganizador() + ";" +
                torneo.getVideojuego() + ";" +
                torneo.getFecha() + ";" +
                torneo.getDescripcion() + ";" +
                torneo.getPremios() + ";" +
                torneo.getEquiposParticipando() + ";" +
                torneo.getBajasTotales() + ";" +
                torneo.getRondasTotales() + ";" +
                torneo.getArmarMasPopular() + ";" +
                torneo.getMuertesPorFuegoAmigo()
                ));
    }

    public void actualizarTorneo(TorneoValorant torneo) {

        String txt =
                torneo.getIdTorneo() + ";" +
                torneo.getNombre() + ";" +
                torneo.getOrganizador() + ";" +
                torneo.getVideojuego() + ";" +
                torneo.getFecha() + ";" +
                torneo.getDescripcion() + ";" +
                torneo.getPremios() + ";" +
                torneo.getEquiposParticipando() + ";" +
                torneo.getBajasTotales() + ";" +
                torneo.getRondasTotales() + ";" +
                torneo.getArmarMasPopular() + ";" +
                torneo.getChampMasPickeado();

        System.out.println("txt persistencia: " + txt);

        operaciones.actualizarRegistro(PATH, String.valueOf(torneo.getNombre()), (txt));
    }

    public void actualizarTorneo(TorneoMoba torneo) {

        operaciones.actualizarRegistro(PATH, String.valueOf(torneo.getNombre()),
                (
                torneo.getIdTorneo() + ";" +
                torneo.getNombre() + ";" +
                torneo.getOrganizador() + ";" +
                torneo.getVideojuego() + ";" +
                torneo.getFecha() + ";" +
                torneo.getDescripcion() + ";" +
                torneo.getPremios() + ";" +
                torneo.getEquiposParticipando() + ";" +
                torneo.getOroTotal() + ";" +
                torneo.getTorretasDestruidas() + ";" +
                torneo.getInhibidoresDestruidos() + ";" +
                torneo.getObjetivoMasCapturados()
        ));
    }
}
