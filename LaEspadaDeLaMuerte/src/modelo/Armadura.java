package modelo;

public class Armadura extends Equipo {

    private static final long serialVersionUID = 1L;

    public Armadura(String nombre, int bonusDefensa) {
        super(nombre, 0, bonusDefensa);
    }

    @Override
    public void equiparEn(Personaje personaje) {
        personaje.cambiarArmadura(this);
    }
}
