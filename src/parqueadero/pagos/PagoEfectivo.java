package parqueadero.pagos;

public class PagoEfectivo implements MedioPago {

    @Override
    public String getNombre() {
        return "EFECTIVO";
    }

    @Override
    public String getEtiqueta() {
        return "Efectivo";
    }

    @Override
    public ResultadoPago procesar(double valor) {
        return new ResultadoPago(valor, "");
    }
}