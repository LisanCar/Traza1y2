package Traza2;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Data
@SuperBuilder
@ToString
public class UnidadMedida {
    private Long id;
    private String denominacion;

    private Set<Articulo> articulos = new HashSet<>();
}
