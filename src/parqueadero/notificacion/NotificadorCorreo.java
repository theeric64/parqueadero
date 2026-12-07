package parqueadero.notificacion;

import parqueadero.modelo.Cliente;
import parqueadero.salida.Salida;

public class NotificadorCorreo implements Notificador {

    private final Salida salida;

    public NotificadorCorreo(Salida salida) {
        this.salida = salida;
    }

    @Override
    public void notificar(Cliente cliente, String asunto, String mensaje) {
        cliente.getCorreo().ifPresent(correo -> {
            salida.linea("[CORREO] Para: " + correo + " | Asunto: " + asunto);
            salida.linea("         " + mensaje);
        });
    }
}