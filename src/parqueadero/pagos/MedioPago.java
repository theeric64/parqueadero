package parqueadero.pagos;

public interface MedioPago {

    String getNombre();

    String getEtiqueta();

    ResultadoPago procesar(double valor);
}