package parqueadero.modelo;

public class Bicicleta extends Vehiculo {

    public static final TipoVehiculo TIPO = new TipoVehiculo("BICICLETA", "Bicicletas", 5, 500);

    public Bicicleta(String codigoFicha) {
        super(codigoFicha, TIPO);
    }
}