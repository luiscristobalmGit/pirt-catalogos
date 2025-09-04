package mx.gob.sev.serv.controller;

import mx.gob.sev.serv.dto.CatalogoResponseDTO;
import mx.gob.sev.serv.service.CatalogosService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/catalogos")
public class CatalogosController {

    private final CatalogosService catalogosService;

    public CatalogosController(CatalogosService catalogosService) {
        this.catalogosService = catalogosService;
    }

    @PostMapping("/accion")
    public ResponseEntity<CatalogoResponseDTO> ejecutarAccion(
            @RequestParam Integer accion,
            @RequestParam Integer idCatalogo,
            @RequestBody(required = false) String json
    ) {
        return ResponseEntity.ok(catalogosService.ejecutarAccion(accion, idCatalogo, json));
    }

    @GetMapping("/{idCatalogo}")
    public ResponseEntity<List<Map<String, Object>>> leerCatalogo(
            @PathVariable Integer idCatalogo
    ) {
        return ResponseEntity.ok(catalogosService.leerCatalogo(idCatalogo));
    }
}
