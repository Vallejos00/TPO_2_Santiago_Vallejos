package modelo;

/** Bruto: ataca al azar, pero si está muy herido se cubre con su escudo. */
public class Orco extends Enemigo {

    private static final long serialVersionUID = 1L;

    public Orco() {
        super("Orco", 180, 0, 24, 8, 5);
    }

    @Override
    public String getDescripcion() {
        return "Bruto: golpea fuerte y se cubre";
    }

    @Override
    public String getSprite() {
        return "orco.png";
    }

    @Override
    public Accion elegirAccion(Batalla batalla) {
        boolean herido = getVida() * 100 / getVidaMaxima() < 40;
        if (herido && !estaDefendiendo() && tiraDado(50)) {
            return new Defender(this);
        }
        return new Atacar(this, personajeAleatorio(batalla));
    }
}
