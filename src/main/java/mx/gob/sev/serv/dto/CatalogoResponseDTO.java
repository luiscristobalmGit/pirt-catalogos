package mx.gob.sev.serv.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CatalogoResponseDTO {
    private int exito;
    private String mensaje;
    private Integer nuevoId;
}
