package mx.gob.sev.serv.service;

import mx.gob.sev.serv.dto.CatalogoResponseDTO;
import java.util.List;
import java.util.Map;

public interface CatalogosService {
    CatalogoResponseDTO ejecutarAccion(Integer accion, Integer idCatalogo, String json);
    List<Map<String, Object>> leerCatalogo(Integer idCatalogo);
}
