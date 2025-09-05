package mx.gob.sev.serv.service;

import jakarta.annotation.PostConstruct;
import mx.gob.sev.serv.dto.CatalogoResponseDTO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Service;

import java.sql.ResultSet;
import java.sql.Types;
import java.util.*;

@Service
public class CatalogosServiceImpl implements CatalogosService {

    private final JdbcTemplate jdbcTemplate;
    private SimpleJdbcCall spCall;

    public CatalogosServiceImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostConstruct
    private void init() {
        this.spCall = new SimpleJdbcCall(jdbcTemplate)
                .withProcedureName("sp_CatalogosCRUD")
                .declareParameters(
                        new SqlParameter("Accion", Types.INTEGER),
                        new SqlParameter("IdCatalogo", Types.INTEGER),
                        new SqlParameter("Json", Types.NVARCHAR),
                        new SqlOutParameter("Exito", Types.INTEGER),
                        new SqlOutParameter("Mensaje", Types.NVARCHAR),
                        new SqlOutParameter("NuevoId", Types.INTEGER)
                )
                .returningResultSet("resultset1", (ResultSet rs, int rowNum) -> {
                    // Usar LinkedHashMap para respetar el orden de columnas del ResultSet
                    Map<String, Object> row = new LinkedHashMap<>();
                    int colCount = rs.getMetaData().getColumnCount();
                    for (int i = 1; i <= colCount; i++) {
                        row.put(rs.getMetaData().getColumnLabel(i), rs.getObject(i));
                    }
                    return row;
                });
    }

    @Override
    public CatalogoResponseDTO ejecutarAccion(Integer accion, Integer idCatalogo, String json) {
        Map<String, Object> inParams = new HashMap<>();
        inParams.put("Accion", accion);
        inParams.put("IdCatalogo", idCatalogo);
        inParams.put("Json", json);

        Map<String, Object> out = spCall.execute(inParams);

        CatalogoResponseDTO response = new CatalogoResponseDTO();
        response.setExito(out.get("Exito") instanceof Number ? ((Number) out.get("Exito")).intValue() : 0);
        response.setMensaje(out.get("Mensaje") != null ? out.get("Mensaje").toString() : null);
        response.setNuevoId(out.get("NuevoId") instanceof Number ? ((Number) out.get("NuevoId")).intValue() : null);

        return response;
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> leerCatalogo(Integer idCatalogo) {
        Map<String, Object> inParams = new HashMap<>();
        inParams.put("Accion", 2);
        inParams.put("IdCatalogo", idCatalogo);
        inParams.put("Json", null);

        Map<String, Object> result = spCall.execute(inParams);
        return (List<Map<String, Object>>) result.getOrDefault("resultset1", Collections.emptyList());
    }
}
