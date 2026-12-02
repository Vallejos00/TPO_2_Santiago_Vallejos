package modelo;

public class UsarHabilidad extends Accion {

    private final Habilidad habilidad;

    public UsarHabilidad(Entidad usuario, Habilidad habilidad, Entidad objetivo) {
        super(usuario, objetivo);
        this.habilidad = habilidad;
    }

    /**
     * El usuario debe poseer la habilidad, y el objetivo debe ser compatible:
     * las de curación van sobre aliados; las ofensivas, sobre un rival vivo.
     */
    @Override
    public boolean esValida() {
        Entidad usuario = getActor();
        Entidad objetivo = getObjetivo();
        if (!usuario.estaViva() || !usuario.getHabilidades().contains(habilidad)) {
            return false;
        }
        if (habilidad.afectaAliados()) {
            return usuario.esAliadoDe(objetivo);
        }
        return !usuario.esAliadoDe(objetivo) && objetivo.estaViva();
    }

    @Override
    public void ejecutar() {
        Entidad usuario = getActor();
        if (!esValida()) {
            setResultado(usuario.getNombre() + " no puede usar " + habilidad.getNombre()
                    + " sobre " + getObjetivo().getNombre() + ".");
            return;
        }
        if (!habilidad.puedeUsarse(usuario)) {
            setResultado(usuario.getNombre() + " no tiene maná para " + habilidad.getNombre() + ".");
            return;
        }
        usuario.consumirMana(habilidad.getCostoMana());
        setResultado(habilidad.aplicarEfecto(usuario, getObjetivo()));
    }
}
