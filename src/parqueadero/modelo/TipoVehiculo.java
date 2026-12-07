package parqueadero.modelo;

public record TipoVehiculo(String nombre, String etiquetaPlural, int cupos, double tarifaPorHora) {

    public double valorPor(long horas) {
        return horas * tarifaPorHora;
    }
}