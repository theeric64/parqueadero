package parqueadero.modelo;

import java.util.Optional;

public class Cliente {

    private final String nombre;
    private final String correo;
    private double totalPagado;

    public Cliente(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }

    public double calcularValor(double tarifaBase) {
        return tarifaBase;
    }

    public String describirValor(String valorFormateado) {
        return valorFormateado;
    }

    public void pagar(double valor) {
        totalPagado = totalPagado + valor;
    }

    public String getNombre() {
        return nombre;
    }

    public Optional<String> getCorreo() {
        return Optional.ofNullable(correo);
    }

    public double getTotalPagado() {
        return totalPagado;
    }
}
