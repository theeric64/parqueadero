package parqueadero.pagos;

public class PagoNequi extends PagoConReferencia {

    public PagoNequi() {
        super("NEQUI-", 1000);
    }

    @Override
    public String getNombre() {
        return "NEQUI";
    }

    @Override
    public String getEtiqueta() {
        return "Nequi";
    }
}