package persistencia;

import java.util.Arrays;

public class PersistenciaId {

    private static final String PATH = "src/persistencia/archivosTxt/identificadoresGuardados.txt";
    Operaciones operaciones = new Operaciones();

    public int idActual(int objetivo) {
        return Integer.parseInt(operaciones.recuperarRegistro(PATH, "0")[objetivo]);
    }

    public void aumentarId(int objetivo) {
        String[] registro = operaciones.recuperarRegistro(PATH, "0");

        registro[objetivo] = Integer.toString(Integer.parseInt(registro[objetivo]) + 1);
        operaciones.actualizarRegistro(PATH, "0",  String.join(";", registro));
    }
}

//0,e,t,c,j