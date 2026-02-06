package clases;

import java.util.Arrays;
import java.util.Date;

public class TorneoValorant extends TorneoFps {

    private String champMasPickeado;

    public TorneoValorant() {
    }

    public TorneoValorant(int idTorneo, String nombre, String organizador, String videojuego, Date fecha, String descripcion, String premios, int bajasTotales, int rondasTotales, String armarMasPopular, String champMasPickeado) {
        super(idTorneo ,nombre, organizador, videojuego, fecha, descripcion, premios, bajasTotales, rondasTotales, armarMasPopular);
        this.champMasPickeado = champMasPickeado;
    }

    public TorneoValorant(int idTorneo, String nombre, String organizador, String videojuego, Date fecha, String descripcion, String premios, int añadirParticipante, int bajasTotales, int rondasTotales, String armarMasPopular, String champMasPickeado) {
        super(idTorneo ,nombre, organizador, videojuego, fecha, descripcion, premios, bajasTotales, rondasTotales, armarMasPopular);
        this.equiposParticipando = añadirParticipante;
        this.champMasPickeado = champMasPickeado;
    }

    public String getChampMasPickeado() {
        return champMasPickeado;
    }
    public void setChampMasPickeado(String champMasPickeado) {
        this.champMasPickeado = champMasPickeado;
    }

    public void aumentarEquiposParticipando() {
        this.setEquiposParticipando(this.getEquiposParticipando() + 1);
    }
}
