package parqueadero.servicio;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import parqueadero.modelo.Registro;
import parqueadero.modelo.TipoVehiculo;
import parqueadero.presentacion.ImpresorReportes;
import parqueadero.repositorio.RepositorioRegistros;

public class ServicioReportes {

    private final RepositorioRegistros repositorio;
    private final ImpresorReportes impresor;
    private final List<TipoVehiculo> tipos;

    public ServicioReportes(RepositorioRegistros repositorio, ImpresorReportes impresor,
            List<TipoVehiculo> tipos) {
        this.repositorio = repositorio;
        this.impresor = impresor;
        this.tipos = tipos;
    }

    public void generarReporteMensual() {
        Map<TipoVehiculo, Integer> cantidades = new LinkedHashMap<>();
        for (TipoVehiculo tipo : tipos) {
            cantidades.put(tipo, 0);
        }
        double ingresos = 0;
        for (Registro r : repositorio.listar()) {
            cantidades.computeIfPresent(r.tipo, (tipo, cantidad) -> cantidad + 1);
            if (!r.activo) {
                ingresos = ingresos + r.valor;
            }
        }
        impresor.imprimirReporteMensual(cantidades, ingresos);
    }
}