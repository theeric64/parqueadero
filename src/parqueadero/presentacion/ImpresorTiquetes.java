package parqueadero.presentacion;

import parqueadero.modelo.Registro;
import parqueadero.salida.Salida;

public class ImpresorTiquetes {

    private final Salida salida;

    public ImpresorTiquetes(Salida salida) {
        this.salida = salida;
    }

    public void imprimirEntrada(Registro registro) {
        salida.linea("==============================");
        salida.linea("     PARQUEADERO EL PARQUE");
        salida.linea("      TIQUETE DE ENTRADA");
        salida.linea("==============================");
        salida.linea("Vehiculo: " + registro.tipo.nombre() + " " + registro.identificador);
        salida.linea("Cliente:  " + registro.cliente.getNombre());
        salida.linea("Entrada:  " + registro.horaEntrada.toLocalTime());
        salida.linea("==============================");
    }

    public void imprimirSalida(Registro registro) {
        salida.linea("==============================");
        salida.linea("     PARQUEADERO EL PARQUE");
        salida.linea("      TIQUETE DE SALIDA");
        salida.linea("==============================");
        salida.linea("Vehiculo: " + registro.tipo.nombre() + " " + registro.identificador);
        salida.linea("Cliente:  " + registro.cliente.getNombre());
        salida.linea("Entrada:  " + registro.horaEntrada.toLocalTime());
        salida.linea("Salida:   " + registro.horaSalida.toLocalTime());
        salida.linea("Tiempo:   " + registro.horas + " h");
        salida.linea("Valor:    " + registro.cliente.describirValor(FormatoMoneda.formatear(registro.valor)));
        salida.linea("Pago:     " + registro.medioPago);
        if (!registro.referencia.equals("")) {
            salida.linea("Ref.:     " + registro.referencia);
        }
        salida.linea("==============================");
    }
}