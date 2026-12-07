package parqueadero.servicio;

import java.time.LocalDateTime;

import parqueadero.modelo.Cliente;
import parqueadero.modelo.Registro;
import parqueadero.modelo.Vehiculo;
import parqueadero.presentacion.ImpresorTiquetes;
import parqueadero.repositorio.RepositorioRegistros;
import parqueadero.salida.Salida;

public class ServicioEntradas {

    private final RepositorioRegistros repositorio;
    private final ImpresorTiquetes impresor;
    private final Salida salida;

    public ServicioEntradas(RepositorioRegistros repositorio, ImpresorTiquetes impresor, Salida salida) {
        this.repositorio = repositorio;
        this.impresor = impresor;
        this.salida = salida;
    }

    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {
        String identificador = vehiculo.getIdentificador();

        if (repositorio.contarActivosPorTipo(vehiculo.getTipo()) >= vehiculo.getTipo().cupos()) {
            salida.linea("No hay cupo para " + vehiculo.getTipo().nombre() + " (" + identificador + ")");
            salida.lineaVacia();
            return;
        }

        Registro registro = new Registro();
        registro.identificador = identificador;
        registro.tipo = vehiculo.getTipo();
        registro.cliente = cliente;
        registro.horaEntrada = hora;
        registro.activo = true;
        repositorio.guardar(registro);

        impresor.imprimirEntrada(registro);
        salida.lineaVacia();
    }
}