package parqueadero.pagos;

public abstract class PagoConReferencia implements MedioPago {

    private final String prefijo;
    private int consecutivo;

    protected PagoConReferencia(String prefijo, int consecutivoInicial) {
        this.prefijo = prefijo;
        this.consecutivo = consecutivoInicial;
    }

    @Override
    public ResultadoPago procesar(double valor) {
        consecutivo++;
        return new ResultadoPago(valor, prefijo + consecutivo);
    }
}