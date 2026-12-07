package parqueadero.caja;

import java.util.LinkedHashMap;
import java.util.Map;

import parqueadero.pagos.CatalogoMediosPago;
import parqueadero.pagos.MedioPago;

public class Caja {

    private final CatalogoMediosPago catalogo;
    private Map<MedioPago, Double> totales;

    public Caja(CatalogoMediosPago catalogo) {
        this.catalogo = catalogo;
        this.totales = nuevosTotales();
    }

    public void registrar(MedioPago medio, double valor) {
        totales.merge(medio, valor, Double::sum);
    }

    public CierreCaja cerrar() {
        CierreCaja cierre = new CierreCaja(totales);
        totales = nuevosTotales();
        return cierre;
    }

    private Map<MedioPago, Double> nuevosTotales() {
        Map<MedioPago, Double> nuevos = new LinkedHashMap<>();
        for (MedioPago medio : catalogo.todos()) {
            nuevos.put(medio, 0.0);
        }
        return nuevos;
    }
}