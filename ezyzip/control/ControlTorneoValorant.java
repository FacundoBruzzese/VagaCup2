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

public class ControlTorneoValorant {

    PersistenciaTorneo persistencia = new PersistenciaTorneo();
    PersistenciaId PersistenciaId = new PersistenciaId();

    public ArrayList<TorneoValorant> recuperarTorneos(String juego) throws ParseException {
        ArrayList<TorneoValorant> torneos = new ArrayList<TorneoValorant>();

        for (String[] datos : persistencia.recuperarTorneos(juego)) {
            torneos.add(new TorneoValorant(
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
                    datos[11]
            ));
        }

        return torneos;
    }
    public void crearTorneo(String nombre, String organizador, String videojuego, Date fecha, String descripcion, String premios, int bajasTotales, int rondasTotales, String armarMasPopular, String champMasPickeado) {
        PersistenciaId.aumentarId(1);
        persistencia.guardarTorneo(new TorneoValorant(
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
                champMasPickeado
        ));
    }

    public TorneoValorant recuperarTorneo(String nombre) throws ParseException {
        String[] datos = persistencia.recuperarTorneo(nombre);
        System.out.println("recuperar torneo:" + Arrays.toString(datos));
        return new TorneoValorant(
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
                datos[11]
        );
    }

    public void actualizarTorneo(int idTorneo, String nombre, String organizador, String videojuego, Date fecha, String descripcion, String premios, int equipoNuevo, int bajasTotales, int rondasTotales, String armarMasPopular, String champMasPickeado) {
        persistencia.borrarTorneo(String.valueOf(idTorneo));
        persistencia.actualizarTorneo(new TorneoValorant(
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
                        champMasPickeado
                )
        );
    }
    public void aumentarParticipantes(String idTorneo) {
        TorneoValorant tv = null;
        try {
            tv = recuperarTorneo(idTorneo);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        tv.aumentarEquiposParticipando();
        actualizarTorneo(
                tv.getIdTorneo(),
                tv.getNombre(),
                tv.getOrganizador(),
                tv.getVideojuego(),
                tv.getFecha(),
                tv.getDescripcion(),
                tv.getPremios(),
                tv.getEquiposParticipando(),
                tv.getBajasTotales(),
                tv.getRondasTotales(),
                tv.getArmarMasPopular(),
                tv.getChampMasPickeado()
        );
    }

    public int idActualTorneo() {
        return PersistenciaId.idActual(1);
    }
}