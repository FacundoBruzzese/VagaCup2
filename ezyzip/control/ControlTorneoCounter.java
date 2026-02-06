package control;

import clases.Equipo;
import clases.TorneoCounter;
import clases.TorneoValorant;
import persistencia.PersistenciaId;
import persistencia.PersistenciaTorneo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;

public class ControlTorneoCounter{

    PersistenciaTorneo persistencia = new PersistenciaTorneo();
    PersistenciaId PersistenciaId = new PersistenciaId();

    public ArrayList<TorneoCounter> recuperarTorneos(String juego) throws ParseException {
        ArrayList<TorneoCounter> torneos = new ArrayList<TorneoCounter>();

        for (String[] datos : persistencia.recuperarTorneos(juego)) {
            System.out.println(Arrays.toString(datos));
            torneos.add(new TorneoCounter(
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
                    datos[10],
                    Integer.parseInt(datos[11])
            ));
        }

        return torneos;
    }

    public void crearTorneo(String nombre, String organizador, String videojuego, Date fecha, String descripcion, String premios, int bajasTotales, int rondasTotales, String armarMasPopular, int muertesPorFuegoAmigo) {
        PersistenciaId.aumentarId(1);
        persistencia.guardarTorneo(new TorneoCounter(
                PersistenciaId.idActual(1),
                nombre,
                organizador,
                videojuego,
                fecha,
                descripcion,
                premios,
                bajasTotales,
                rondasTotales,
                armarMasPopular,
                muertesPorFuegoAmigo
        ));
    }

    public TorneoCounter recuperarTorneo(String nombre) throws ParseException {
        String[] datos = persistencia.recuperarTorneo(nombre);
        return new TorneoCounter(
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
                datos[10],
                Integer.parseInt(datos[11])
        );
    }

    public void actualizarTorneo(int idTorneo, String nombre, String organizador, String videojuego, Date fecha, String descripcion, String premios, int equipoNuevo, int bajasTotales, int rondasTotales, String armarMasPopular, int muertesPorFuegoAmigo) {
        TorneoCounter torneo = new TorneoCounter(
                idTorneo,
                nombre,
                organizador,
                videojuego,
                fecha,
                descripcion,
                premios,
                equipoNuevo,
                bajasTotales,
                rondasTotales,
                armarMasPopular,
                muertesPorFuegoAmigo
                );
        persistencia.borrarTorneo(String.valueOf(idTorneo));
        persistencia.actualizarTorneo(torneo);
    }

    public void borrarTorneo(String nombre) {
        persistencia.borrarTorneo(nombre);
    }

    public void aumentarParticipantes(String idTorneo) {
        TorneoCounter tc = null;
        try {
            tc = recuperarTorneo(idTorneo);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        tc.aumentarEquiposParticipando();
        actualizarTorneo(
                tc.getIdTorneo(),
                tc.getNombre(),
                tc.getOrganizador(),
                tc.getVideojuego(),
                tc.getFecha(),
                tc.getDescripcion(),
                tc.getPremios(),
                tc.getEquiposParticipando(),
                tc.getBajasTotales(),
                tc.getRondasTotales(),
                tc.getArmarMasPopular(),
                tc.getMuertesPorFuegoAmigo()
        );
    }

    public int idActualTorneo() {
        return PersistenciaId.idActual(1);
    }

}
