package modelo;

public class Atacar extends Accion {

    public Atacar(Entidad atacante, Entidad objetivo) {
        super(atacante, objetivo);
    }

    /** Se ataca a un rival vivo; nunca a un aliado ni a uno mismo. */
    @Override
    public boolean esValida() {
        return getActor().estaViva()
                && getObjetivo().estaViva()
                && !getActor().esAliadoDe(getObjetivo());
    }

    @Override
    public void ejecutar() {
        Entidad atacante = getActor();
        Entidad objetivo = getObjetivo();
        if (!esValida()) {
            setResultado(atacante.getNombre() + " no puede atacar a " + objetivo.getNombre() + ".");
            return;
        }

        int danio = Math.max(1, atacante.getAtaque() - objetivo.getDefensa());
        int antes = objetivo.getVida();
        objetivo.recibirDanio(danio);
        int real = antes - objetivo.getVida();

        String mensaje = atacante.getNombre() + " atacó a " + objetivo.getNombre()
                + " por " + real + " de daño.";
        if (!objetivo.estaViva()) {
            mensaje += " " + objetivo.getNombre() + " fue derrotado.";
        }
        setResultado(mensaje);
    }
}
