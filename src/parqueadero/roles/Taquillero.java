package parqueadero.roles;

import java.time.LocalDateTime;

import parqueadero.modelo.Cliente;
import parqueadero.modelo.Vehiculo;
import parqueadero.servicio.ServicioEntradas;
import parqueadero.servicio.ServicioSalidas;

public class Taquillero implements OperacionesTaquilla {

    private final String nombre;
    private final ServicioEntradas entradas;
    private final ServicioSalidas salidas;

    public Taquillero(String nombre, ServicioEntradas entradas, ServicioSalidas salidas) {
        this.nombre = nombre;
        this.entradas = entradas;
        this.salidas = salidas;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {
        entradas.registrarEntrada(vehiculo, cliente, hora);
    }

    @Override
    public void registrarSalida(String identificador, LocalDateTime hora, String medioPago) {
        salidas.registrarSalida(identificador, hora, medioPago);
    }
}