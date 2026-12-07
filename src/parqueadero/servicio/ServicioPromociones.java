package parqueadero.servicio;

import parqueadero.modelo.Registro;
import parqueadero.notificacion.Notificador;
import parqueadero.repositorio.RepositorioRegistros;
import parqueadero.salida.Salida;

public class ServicioPromociones {

    private final RepositorioRegistros repositorio;
    private final Notificador notificador;
    private final Salida salida;

    public ServicioPromociones(RepositorioRegistros repositorio, Notificador notificador, Salida salida) {
        this.repositorio = repositorio;
        this.notificador = notificador;
        this.salida = salida;
    }

    public void enviarCorreoPromocional(String mensaje) {
        for (Registro r : repositorio.listar()) {
            notificador.notificar(r.cliente, "Promocion", mensaje);
        }
        salida.lineaVacia();
    }
}