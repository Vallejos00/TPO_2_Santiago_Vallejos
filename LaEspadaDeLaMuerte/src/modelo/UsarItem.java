package modelo;

public class UsarItem extends Accion {

    private final Item item;

    public UsarItem(Entidad usuario, Item item) {
        super(usuario, usuario);
        this.item = item;
    }

    /** Solo se puede usar un ítem que realmente está en el inventario de quien lo usa. */
    @Override
    public boolean esValida() {
        return getActor().estaViva() && getActor().poseeItem(item);
    }

    @Override
    public void ejecutar() {
        Entidad usuario = getActor();
        if (!esValida()) {
            setResultado(usuario.getNombre() + " no tiene ese ítem.");
            return;
        }
        item.aplicarEfecto(usuario);
        usuario.descartarItem(item);
        setResultado(item.mensajeDeUso(usuario));
    }
}
