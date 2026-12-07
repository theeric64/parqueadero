package parqueadero.modelo;

public class Carro extends Vehiculo {

    public static final TipoVehiculo TIPO = new TipoVehiculo("CARRO", "Carros", 2, 4000);

    public Carro(String placa) {
        super(placa, TIPO);
    }
}