package clases;

import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public abstract class Torneo {

    protected int idTorneo;

    protected String nombre;

    protected String organizador;

    protected String videojuego;

    protected Date fecha;

    protected String descripcion;

    protected String premios;

    protected Equipo[][] bracket;

    protected int equiposParticipando;

    public Torneo() {
    }

    public Torneo(int idTorneo, String nombre, String organizador, String videojuego, Date fecha, String descripcion, String premios) {
        this.idTorneo = idTorneo;
        this.nombre = nombre;
        this.organizador = organizador;
        this.videojuego = videojuego;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.premios = premios;
        this.equiposParticipando = 0;

//        this.bracket = mezclarBracket(equipos);
    }

    public int getIdTorneo() {
        return idTorneo;
    }

    public void setIdTorneo(int idTorneo) {
        this.idTorneo = idTorneo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getOrganizador() {
        return organizador;
    }

    public void setOrganizador(String organizador) {
        this.organizador = organizador;
    }

    public String getVideojuego() {
        return videojuego;
    }

    public void setVideojuego(String videojuego) {
        this.videojuego = videojuego;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPremios() {
        return premios;
    }

    public void setPremios(String premios) {
        this.premios = premios;
    }

    public Equipo[][] getBracket() {
        return bracket;
    }

    public void setBracket(Equipo[][] bracket) {
        this.bracket = bracket;
    }

    public int getEquiposParticipando() {
        return equiposParticipando;
    }

    public void setEquiposParticipando(int equiposParticipando) {
        this.equiposParticipando = equiposParticipando;
    }


}

//String[] listaEquipos = {"1", "2", "3", "4", "5", "6"};
//String[][] brackets = new String[listaEquipos.length / 2][2];
//int x = 0;
//List<String> listaEquipo = Arrays.asList(listaEquipos);
//        Collections.shuffle(listaEquipo);
//
//        for (int i = 0; i < listaEquipos.length; i++){
//
//brackets[x][i%2] = listaEquipos[i];
//        if (i % 2 == 1) {
//x++;
//        }
//        }
//
//        System.out.println(Arrays.toString(brackets[0]));
//        System.out.println(Arrays.toString(brackets[1]));
//        System.out.println(Arrays.toString(brackets[2]));
//        }