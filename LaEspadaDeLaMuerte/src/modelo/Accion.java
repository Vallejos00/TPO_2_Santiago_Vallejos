package modelo;

public abstract class Accion {

    private final Entidad actor;
    private final Entidad objetivo;
    private String resultado = "";

    protected Accion(Entidad actor, Entidad objetivo) {
        this.actor = actor;
        this.objetivo = objetivo;
    }

    public abstract void ejecutar();

    /**
     * Reglas propias de cada acción (quién puede hacer qué y sobre quién).
     * El modelo se protege solo: ejecutar() no hace nada si la acción no es válida.
     */
    public abstract boolean esValida();

    protected void setResultado(String resultado) {
        this.resultado = resultado;
    }

    /** Texto que describe lo que pasó al ejecutar la acción (para el registro). */
    public String getResultado() {
        return resultado;
    }

    /** Quien realiza la acción. */
    public Entidad getActor() {
        return actor;
    }

    /** Sobre quién recae la acción (puede ser el mismo actor). */
    public Entidad getObjetivo() {
        return objetivo;
    }
}
