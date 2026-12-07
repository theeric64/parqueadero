package parqueadero.pagos;

public class PagoTarjeta implements MedioPago {

    @Override
    public String getNombre() {
        return "TARJETA";
    }

    @Override
    public String getEtiqueta() {
        return "Tarjeta";
    }

    @Override
    public ResultadoPago procesar(double valor) {
        return new ResultadoPago(valor + (valor * 0.03), "");
    }
}