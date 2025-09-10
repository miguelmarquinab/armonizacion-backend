package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoProcesoRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistros;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistrosEstado;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistrosInconsistencias;
import java.util.List;

public interface IProcesarInformacionService {

    Boolean verificarArchivos(int idCarga);

    void IniciarProcesarLote(int idCarga, String usuarioRegistro);

    void ProcesarLote(int idCarga, String usuarioRegistro);

    void ReProcesarLote(int idCarga, String usuarioRegistro);

    List<ConsolidadoProcesoRequest> ListarConsolidadoProceso(int idCarga, int numeroPagina, int tamanioPagina);

    List<ConsolidadoTotalRegistros> ListarConsolidadoTotal(int idCarga);

    List<ConsolidadoTotalRegistrosEstado> ListarConsolidadoEstado(int idCarga);

    List<ConsolidadoTotalRegistrosInconsistencias> ListarConsolidadoInconsistencias(int idCarga);
}
