package parqueadero.notificacion;

import parqueadero.modelo.Cliente;

public interface Notificador {

    void notificar(Cliente cliente, String asunto, String mensaje);
}