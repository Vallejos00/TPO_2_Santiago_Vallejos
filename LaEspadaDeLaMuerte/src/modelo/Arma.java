package modelo;

public class Arma extends Equipo {

    private static final long serialVersionUID = 1L;

    public Arma(String nombre, int bonusAtaque) {
        super(nombre, bonusAtaque, 0);
    }

    @Override
    public void equiparEn(Personaje personaje) {
        personaje.cambiarArma(this);
    }
}
