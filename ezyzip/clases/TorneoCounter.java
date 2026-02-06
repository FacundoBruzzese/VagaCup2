package clases;

import java.util.Date;

public class TorneoCounter extends TorneoFps {

    private int muertesPorFuegoAmigo;

    public TorneoCounter() {
    }

    public TorneoCounter(int idTorneo, String nombre, String organizador, String videojuego, Date fecha, String descripcion, String premios,int bajasTotales, int rondasTotales, String armarMasPopular, int muertesPorFuegoAmigo) {
        super(idTorneo, nombre, organizador, videojuego, fecha, descripcion, premios, bajasTotales, rondasTotales, armarMasPopular);
        this.muertesPorFuegoAmigo = muertesPorFuegoAmigo;
    }

    public TorneoCounter(int idTorneo, String nombre, String organizador, String videojuego, Date fecha, String descripcion, String premios, int añadirParticipante, int bajasTotales, int rondasTotales, String armarMasPopular, int muertesPorFuegoAmigo) {
        super(idTorneo, nombre, organizador, videojuego, fecha, descripcion, premios, bajasTotales, rondasTotales, armarMasPopular);
        this.equiposParticipando = añadirParticipante;
        this.muertesPorFuegoAmigo = muertesPorFuegoAmigo;
    }

    public int getMuertesPorFuegoAmigo() {
        return muertesPorFuegoAmigo;
    }

    public void setMuertesPorFuegoAmigo(int muertesPorFuegoAmigo) {
        this.muertesPorFuegoAmigo = muertesPorFuegoAmigo;
    }

    public void aumentarEquiposParticipando() {
        this.setEquiposParticipando(this.getEquiposParticipando() + 1);
    }
}

