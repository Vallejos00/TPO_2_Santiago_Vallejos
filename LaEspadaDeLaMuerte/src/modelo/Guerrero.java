package modelo;

public class Guerrero extends Personaje {

    private static final long serialVersionUID = 1L;

    public Guerrero(String nombre) {
        super(nombre, 120, 40, 18, 10, 8);
        agregarHabilidad(new HabilidadOfensiva("Golpe Brutal", 10, 20));
    }

    @Override
    public String getDescripcion() {
        return "Tanque y daño físico";
    }

    @Override
    public String getSprite() {
        return "guerrero.png";
    }
}
