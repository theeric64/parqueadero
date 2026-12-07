package parqueadero.presentacion;

import java.util.Map;

import parqueadero.caja.CierreCaja;
import parqueadero.modelo.TipoVehiculo;
import parqueadero.pagos.MedioPago;
import parqueadero.salida.Salida;

public class ImpresorReportes {

    private final Salida salida;

    public ImpresorReportes(Salida salida) {
        this.salida = salida;
    }

    public void imprimirCierreCaja(CierreCaja cierre) {
        salida.linea("======= CIERRE DE CAJA =======");
        for (Map.Entry<MedioPago, Double> linea : cierre.totales().entrySet()) {
            salida.linea(String.format("%-9s ", linea.getKey().getEtiqueta() + ":")
                    + FormatoMoneda.formatear(linea.getValue()));
        }
        salida.linea("Total:    " + FormatoMoneda.formatear(cierre.total()));
        salida.linea("==============================");
        salida.lineaVacia();
    }

    public void imprimirReporteMensual(Map<TipoVehiculo, Integer> cantidades, double ingresos) {
        salida.linea("====== REPORTE MENSUAL =======");
        for (Map.Entry<TipoVehiculo, Integer> linea : cantidades.entrySet()) {
            salida.linea(String.format("%-11s ", linea.getKey().etiquetaPlural() + ":") + linea.getValue());
        }
        salida.linea("Ingresos:   " + FormatoMoneda.formatear(ingresos));
        salida.linea("==============================");
        salida.lineaVacia();
    }
}