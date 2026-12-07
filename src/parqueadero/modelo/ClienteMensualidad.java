package parqueadero.modelo;

public class ClienteMensualidad extends Cliente {

    public ClienteMensualidad(String nombre, String correo) {
        super(nombre, correo);
    }

    @Override
    public double calcularValor(double tarifaBase) {
        return 0;
    }

    @Override
    public String describirValor(String valorFormateado) {
        return "Mensualidad";
    }
}