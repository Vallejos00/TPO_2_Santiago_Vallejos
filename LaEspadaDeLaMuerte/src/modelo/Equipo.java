package modelo;

/**
 * Ítem equipable: en vez de gastarse, modifica las estadísticas del personaje mientras lo lleva puesto.
 * Se usa desde el menú "Item" como cualquier otro ítem; el equipo anterior vuelve al inventario.
 */
public abstract class Equipo extends Item {

    private static final long serialVersionUID = 1L;

    private final int bonusAtaque;
    private final int bonusDefensa;

    protected Equipo(String nombre, int bonusAtaque, int bonusDefensa) {
        super(nombre + " (" + resumen(bonusAtaque, bonusDefensa) + ")");
        this.bonusAtaque = bonusAtaque;
        this.bonusDefensa = bonusDefensa;
    }

    /** Cada tipo de equipo decide en qué ranura del personaje se coloca. */
    public abstract void equiparEn(Personaje personaje);

    @Override
    public void aplicarEfecto(Entidad entidad) {
        entidad.equipar(this);
    }

    @Override
    public String mensajeDeUso(Entidad usuario) {
        return usuario.getNombre() + " se equipó " + getNombre() + ".";
    }

    private static String resumen(int ataque, int defensa) {
        StringBuilder sb = new StringBuilder();
        if (ataque != 0) {
            sb.append("+").append(ataque).append(" ATQ");
        }
        if (defensa != 0) {
            sb.append(sb.length() > 0 ? " " : "").append("+").append(defensa).append(" DEF");
        }
        return sb.toString();
    }

    public int getBonusAtaque() { return bonusAtaque; }
    public int getBonusDefensa() { return bonusDefensa; }
}
