package modelo;

import java.io.Serializable;

public abstract class Item implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String nombre;

    public Item(String nombre) {
        this.nombre = nombre;
    }

    public abstract void aplicarEfecto(Entidad entidad);

    /** Texto para el registro de batalla; cada tipo de ítem puede decirlo a su manera. */
    public String mensajeDeUso(Entidad usuario) {
        return usuario.getNombre() + " usó " + nombre + ".";
    }

    public String getNombre() { return nombre; }
}
