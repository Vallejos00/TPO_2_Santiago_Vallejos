package controlador;

import java.util.ArrayList;
import java.util.List;

import dto.EntidadDTO;
import modelo.Entidad;

/** Convierte objetos del modelo en DTOs para que las vistas no dependan del modelo. */
final class ConversorDTO {

    private ConversorDTO() {
    }

    /** Cada entidad sabe su descripción, su sprite y su nivel: acá solo se copian los datos. */
    static EntidadDTO entidad(Entidad e) {
        return new EntidadDTO(
            e.getNombre(), e.getSprite(), e.getDescripcion(),
            e.getVida(), e.getVidaMaxima(),
            e.getMana(), e.getManaMaximo(),
            e.getAtaque(), e.getDefensa(), e.getVelocidad(),
            e.getNivel(), e.estaDefendiendo());
    }

    static List<EntidadDTO> entidades(List<? extends Entidad> lista) {
        List<EntidadDTO> dtos = new ArrayList<>();
        for (Entidad e : lista) {
            dtos.add(entidad(e));
        }
        return dtos;
    }
}
