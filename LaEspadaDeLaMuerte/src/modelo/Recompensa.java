package modelo;

import java.io.Serializable;

public class Recompensa implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int experiencia;
    private final int oro;
    private boolean otorgada;

    public Recompensa(int experiencia, int oro) {
        this.experiencia = experiencia;
        this.oro = oro;
    }

    /** El oro va a la partida; la experiencia, a cada personaje que sigue vivo. */
    public void otorgarRecompensa(Partida partida) {
        if (otorgada) {
            return;   // una recompensa se cobra una sola vez
        }
        otorgada = true;
        partida.agregarOro(oro);
        for (Personaje p : partida.getParty().getPersonajesVivos()) {
            p.ganarExperiencia(experiencia);
        }
    }

    public boolean estaOtorgada() { return otorgada; }
    public int getExperiencia() { return experiencia; }
    public int getOro() { return oro; }
}
