package persistencia;

import clases.*;

import java.util.ArrayList;
import java.util.Arrays;

public class PersistenciaEquipo {

    private static final String PATH = "src/persistencia/archivosTxt/equiposGuardados.txt";
    Operaciones operaciones = new Operaciones();

    public void guardarEquipo(Equipo equipo) {

        operaciones.agregarRegistro(PATH,
                equipo.getIdEquipo() + ";" +
                        equipo.getNombre() + ";" +
                        equipo.getResponsable() + ";" +
                        Arrays.toString(equipo.getJugadores()).trim() + ";" +
                        equipo.getIdTorneo() + ";" +
                        equipo.getVictorias() + ";" +
                        equipo.getDerrotas()
        );
    }

    public String[] recuperarEquipo(String objetivo) {
        return operaciones.recuperarRegistro(PATH, objetivo);
    }

    public ArrayList<String[]> recuperarEquipos() {
        return  operaciones.recuperarRegistros(PATH);
    }

    public void actualizarEquipo(Equipo equipo) {
        operaciones.actualizarRegistro(PATH, String.valueOf(equipo.getIdEquipo()),
                equipo.getIdEquipo() + ";" +
                        equipo.getNombre() + ";" +
                        equipo.getResponsable() + ";" +
                        Arrays.toString(equipo.getJugadores()).trim() + ";" +
                        equipo.getIdTorneo() + ";" +
                        equipo.getVictorias() + ";" +
                        equipo.getDerrotas()
        );
    }

    public void borrarEquipo(String objetivo) {
        operaciones.borrarRegistro(PATH, objetivo);
    }

}
