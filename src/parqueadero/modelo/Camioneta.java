package parqueadero.modelo;

public class Camioneta extends Vehiculo {

    public static final TipoVehiculo TIPO = new TipoVehiculo("CAMIONETA", "Camionetas", 1, 5000);

    public Camioneta(String placa) {
        super(placa, TIPO);
    }
}