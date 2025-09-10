package api.ArmonizacionCatastral.Service;

import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoProcesoRequest;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistros;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistrosEstado;
import api.ArmonizacionCatastral.Model.InformacionProcesada.ConsolidadoTotalRegistrosInconsistencias;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import api.ArmonizacionCatastral.Repository.ProcesarInformacionRepository;
import java.util.List;

@Service
public class ProcesarInformacionServiceImpl implements IProcesarInformacionService {

    @Autowired
    private ProcesarInformacionRepository repository;

    @Override
    @Transactional
    public void ProcesarLote(int idCarga, String usuarioRegistro) {
        System.out.println("CARGA DATOS AL ESQUEMA PROCESAMIENTO: " + idCarga);
        repository.Proceso_CargaDatosEsquemaProcesamiento(idCarga, usuarioRegistro);
        System.out.println("CORRE PROCESO DE VALIDACIONES");
        repository.Proceso_ProcesaValidaciones(idCarga, usuarioRegistro);
        System.out.println("MARCAR LOS OBSERVADOS");
        repository.Proceso_ObtieneRegistrosObservados(idCarga, usuarioRegistro);
        System.out.println("TERMINA PROCESO");
        repository.Proceso_Termina(idCarga, usuarioRegistro);
    }

    @Override
    public Boolean verificarArchivos(int idCarga) {
        return repository.verificarArchivos(idCarga);
    }

    @Override
    public void ReProcesarLote(int idCarga, String usuarioRegistro) {
        repository.ReProcesarLote(idCarga, usuarioRegistro);

    }

    @Override
    public void IniciarProcesarLote(int idCarga, String usuarioRegistro) {
        repository.Proceso_Inicia(idCarga, usuarioRegistro);

    }

    @Override
    public List<ConsolidadoProcesoRequest> ListarConsolidadoProceso(int idCarga, int numeroPagina, int tamanioPagina) {
        return repository.ListarConsolidadoProceso(idCarga, numeroPagina, tamanioPagina);
    }

    @Override
    public List<ConsolidadoTotalRegistros> ListarConsolidadoTotal(int idCarga) {
        return repository.ListarConsolidadoTotal(idCarga);
    }

    @Override
    public List<ConsolidadoTotalRegistrosEstado> ListarConsolidadoEstado(int idCarga) {
        return repository.ListarConsolidadoEstado(idCarga);
    }

    @Override
    public List<ConsolidadoTotalRegistrosInconsistencias> ListarConsolidadoInconsistencias(int idCarga) {
        return repository.ListarConsolidadoInconsistencias(idCarga);

    }

}
