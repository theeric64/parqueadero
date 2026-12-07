package parqueadero.caja;

import java.util.Map;

import parqueadero.pagos.MedioPago;

public record CierreCaja(Map<MedioPago, Double> totales) {

    public double total() {
        double total = 0;
        for (double valor : totales.values()) {
            total = total + valor;
        }
        return total;
    }
}