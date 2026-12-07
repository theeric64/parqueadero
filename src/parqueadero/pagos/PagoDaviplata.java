package parqueadero.pagos;

public class PagoDaviplata extends PagoConReferencia {

    public PagoDaviplata() {
        super("DAVIPLATA-", 2000);
    }

    @Override
    public String getNombre() {
        return "DAVIPLATA";
    }

    @Override
    public String getEtiqueta() {
        return "Daviplata";
    }
}