package parqueadero.modelo;

public class ClienteEstudiante extends Cliente {

    public ClienteEstudiante(String nombre, String correo) {
        super(nombre, correo);
    }

    @Override
    public double calcularValor(double tarifaBase) {
        return tarifaBase - (tarifaBase * 0.10);
    }
}