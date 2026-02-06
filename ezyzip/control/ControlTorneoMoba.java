package control;

import clases.TorneoCounter;
import clases.TorneoMoba;
import clases.TorneoValorant;
import persistencia.PersistenciaId;
import persistencia.PersistenciaTorneo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;

public class ControlTorneoMoba{

    PersistenciaTorneo persistencia = new PersistenciaTorneo();
    PersistenciaId PersistenciaId = new PersistenciaId();

    public ArrayList<TorneoMoba> recuperarTorneos(String juego) throws ParseException {
        ArrayList<TorneoMoba> torneos = new ArrayList<TorneoMoba>();

        for (String[] torneo : persistencia.recuperarTorneos(juego)) {
            torneos.add(new TorneoMoba(
                    Integer.parseInt(torneo[0]),
                    torneo[1],
                    torneo[2],
                    torneo[3],
                    new SimpleDateFormat("dd-MM-yyyy").parse("01-02-2002"),
                    torneo[5],
                    torneo[6],
                    Integer.parseInt(torneo[7]),
                    Integer.parseInt(torneo[8]),
                    Integer.parseInt(torneo[9]),
                    Integer.parseInt(torneo[10]),
                    torneo[11]
            ));
        }

        return torneos;
    }

    public void crearTorneo(String nombre, String organizador, String videojuego, Date fecha, String descripcion, String premios, int oroTotal, int torretasDestruidas, int inhibidoresDestruidos, String objetivoMasCapturados) {
        PersistenciaId.aumentarId(1);
        persistencia.guardarTorneo(new TorneoMoba(
                PersistenciaId.idActual(1),
                nombre,
                organizador,
                videojuego,
                fecha,
                descripcion,
                premios,
                oroTotal,
                torretasDestruidas,
                inhibidoresDestruidos,
                objetivoMasCapturados
        ));
    }

    public TorneoMoba recuperarTorneo(String nombre) throws ParseException {
        String[] datos = persistencia.recuperarTorneo(nombre);
        return new TorneoMoba(
                Integer.parseInt(datos[0]),
                datos[1],
                datos[2],
                datos[3],
                new SimpleDateFormat("dd-MM-yyyy").parse("01-02-2002"),
                datos[5],
                datos[6],
                Integer.parseInt(datos[7]),
                Integer.parseInt(datos[8]),
                Integer.parseInt(datos[9]),
                Integer.parseInt(datos[10]),
                datos[11]
        );
    }

    public void actualizarTorneo(int idTorneo, String nombre, String organizador, String videojuego, Date fecha, String descripcion, String premios, int equipoNuevo, int oroTotal, int torretasDestruidas, int inhibidoresDestruidos, String objetivoMasCapturados) {
        persistencia.borrarTorneo(String.valueOf(idTorneo));
        persistencia.actualizarTorneo(new TorneoMoba(
                idTorneo,
                nombre,
                organizador,
                videojuego,
                fecha,
                descripcion,
                premios,
                equipoNuevo,
                oroTotal,
                torretasDestruidas,
                inhibidoresDestruidos,
                objetivoMasCapturados
                )
        );
    }

    public void aumentarParticipantes(String idTorneo) {
        TorneoMoba tm = null;
        try {
            tm = recuperarTorneo(idTorneo);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        tm.aumentarEquiposParticipando();
        actualizarTorneo(
                tm.getIdTorneo(),
                tm.getNombre(),
                tm.getOrganizador(),
                tm.getVideojuego(),
                tm.getFecha(),
                tm.getDescripcion(),
                tm.getPremios(),
                tm.getEquiposParticipando(),
                tm.getOroTotal(),
                tm.getTorretasDestruidas(),
                tm.getInhibidoresDestruidos(),
                tm.getObjetivoMasCapturados()
        );
    }

    public int idActualTorneo() {
        return PersistenciaId.idActual(1);
    }
}
