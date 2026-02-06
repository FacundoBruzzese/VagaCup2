package control;

import clases.Equipo;
import clases.TorneoValorant;
import persistencia.PersistenciaEquipo;
import persistencia.PersistenciaId;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ControlEquipo {

    PersistenciaEquipo persistencia = new PersistenciaEquipo();
    PersistenciaId PersistenciaId = new PersistenciaId();

    public void crearEquipo( String nombre, String responsable, String[] jugadores, int victorias, int derrotas) {
        PersistenciaId.aumentarId(2);
        Equipo equipo = new Equipo(
                PersistenciaId.idActual(2),
                nombre,
                responsable,
                jugadores,
                victorias,
                derrotas
        );
        equipo.setIdTorneo(0);
        persistencia.guardarEquipo(equipo);
    }

    public Equipo recuperarEquipo(String idEquipo) {
        String[] datos = persistencia.recuperarEquipo(idEquipo);
        return new Equipo(
                Integer.parseInt(datos[0]),
                datos[1],
                datos[2],
                datos[3].replace("[","").replace("]","").trim().split(","),
                Integer.parseInt(datos[6]),
                Integer.parseInt(datos[5])
        );
    }

    public void actualizarEquipo(int idEquipo, String nombre, String responsable, String[] jugadores, int victorias, int derrotas) {
        persistencia.actualizarEquipo(new Equipo(
                idEquipo,
                nombre,
                responsable,
                jugadores,
                victorias,
                derrotas
        ));
    }

    public void asignarTorneo(String idEquipo, String idTorneo) {
        String[] datos = persistencia.recuperarEquipo(idEquipo);
        Equipo equipo = new Equipo(
                Integer.parseInt(datos[0]),
                datos[1],
                datos[2],
                datos[3].replace("[","").replace("]","").trim().split(","),
                Integer.parseInt(datos[4]),
                Integer.parseInt(datos[5])
        );
        equipo.setIdTorneo(Integer.parseInt(idTorneo));
        persistencia.actualizarEquipo(equipo);
    }

    public void borrarEquipo(String idEquipo) {
        persistencia.borrarEquipo(idEquipo);
    }

    public int idActualEquipo() {
        return PersistenciaId.idActual(2);
    }

    public Equipo[][] armarBracket(String idTorneo) {
        ArrayList<Equipo> listaEquipos = new ArrayList<Equipo>();

        for (String[] datos : persistencia.recuperarEquipos()) {
            if (datos[4].equals(idTorneo)) {
                listaEquipos.add(new Equipo(
                        Integer.parseInt(datos[0]),
                        datos[1],
                        datos[2],
                        datos[3].replace("[","").replace("]","").trim().split(","),
                        Integer.parseInt(datos[4]),
                        Integer.parseInt(datos[5])
                ));
            }
        }

            return armarBracketLogica(listaEquipos);
    }

    public Equipo[][] armarBracketLogica(ArrayList<Equipo> listaEquipos) {
        Equipo[][] bracketArmado = new Equipo[listaEquipos.size() / 2][2];
        int x = 0;
        Collections.shuffle(listaEquipos);
        for (int i = 0; i < listaEquipos.size(); i++){

            bracketArmado[x][i%2] = listaEquipos.get(i);
            if (i % 2 == 1) {
                x++;
            }
        }

        return bracketArmado;
    }

}
