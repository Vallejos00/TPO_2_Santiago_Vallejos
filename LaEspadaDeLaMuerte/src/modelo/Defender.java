package modelo;

public class Defender extends Accion {

    public Defender(Entidad entidad) {
        super(entidad, entidad);
    }

    @Override
    public boolean esValida() {
        return getActor().estaViva();
    }

    @Override
    public void ejecutar() {
        Entidad entidad = getActor();
        if (!esValida()) {
            setResultado(entidad.getNombre() + " no puede defenderse.");
            return;
        }
        entidad.setDefendiendo(true);
        setResultado(entidad.getNombre() + " se defiende: recibirá menos daño hasta su próximo turno.");
    }
}
