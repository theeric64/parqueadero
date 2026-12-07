package parqueadero.modelo;

public class Moto extends Vehiculo {

    public static final TipoVehiculo TIPO = new TipoVehiculo("MOTO", "Motos", 3, 2000);

    public Moto(String placa) {
        super(placa, TIPO);
    }
}