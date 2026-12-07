package parqueadero.servicio;

import parqueadero.caja.Caja;
import parqueadero.presentacion.ImpresorReportes;

public class ServicioCaja {

    private final Caja caja;
    private final ImpresorReportes impresor;

    public ServicioCaja(Caja caja, ImpresorReportes impresor) {
        this.caja = caja;
        this.impresor = impresor;
    }

    public void cerrarCaja() {
        impresor.imprimirCierreCaja(caja.cerrar());
    }
}