package modelo;

public abstract class Personaje extends Entidad {

    private static final long serialVersionUID = 1L;

    private int nivel;
    private int experiencia;
    private final Inventario inventario;
    private Arma arma;
    private Armadura armadura;

    public Personaje(String nombre, int vidaMaxima, int manaMaximo,
                     int ataque, int defensa, int velocidad) {
        super(nombre, vidaMaxima, manaMaximo, ataque, defensa, velocidad);
        this.nivel = 1;
        this.experiencia = 0;
        this.inventario = new Inventario();
    }

    public void ganarExperiencia(int cantidad) {
        experiencia += cantidad;
        while (experiencia >= experienciaParaSubir()) {
            subirNivel();
        }
    }

    public void subirNivel() {
        experiencia = Math.max(0, experiencia - experienciaParaSubir());
        nivel++;
        aumentarEstadisticas(10, 5, 2, 1);
    }

    private int experienciaParaSubir() {
        return nivel * 100;
    }

    @Override
    public boolean esHeroe() {
        return true;
    }

    // ---- Inventario y equipo ----

    @Override
    public boolean poseeItem(Item item) {
        return inventario.contiene(item);
    }

    @Override
    public void descartarItem(Item item) {
        inventario.eliminarItem(item);
    }

    /** Cada tipo de equipo sabe en qué ranura va (double dispatch: sin instanceof). */
    @Override
    public void equipar(Equipo equipo) {
        equipo.equiparEn(this);
    }

    /** El arma anterior, si había, vuelve al inventario. */
    void cambiarArma(Arma nueva) {
        if (arma != null) {
            inventario.agregarItem(arma);
        }
        arma = nueva;
    }

    void cambiarArmadura(Armadura nueva) {
        if (armadura != null) {
            inventario.agregarItem(armadura);
        }
        armadura = nueva;
    }

    @Override
    protected int bonusAtaque() {
        return (arma == null ? 0 : arma.getBonusAtaque())
             + (armadura == null ? 0 : armadura.getBonusAtaque());
    }

    @Override
    protected int bonusDefensa() {
        return (arma == null ? 0 : arma.getBonusDefensa())
             + (armadura == null ? 0 : armadura.getBonusDefensa());
    }

    public Arma getArma() { return arma; }
    public Armadura getArmadura() { return armadura; }

    @Override
    public int getNivel() { return nivel; }
    public int getExperiencia() { return experiencia; }
    public Inventario getInventario() { return inventario; }
}
