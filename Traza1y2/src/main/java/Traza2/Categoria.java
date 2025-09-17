package Traza2;

import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Data
@Builder
@ToString
public class Categoria {
    private Long id;
    private String denominacion;

    @Builder.Default
    private Set<Articulo> articulos=new HashSet<>();
}
