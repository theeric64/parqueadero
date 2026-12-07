package parqueadero.servicio;

import java.time.LocalDateTime;
import java.util.Optional;

import parqueadero.caja.Caja;
import parqueadero.modelo.Registro;
import parqueadero.notificacion.Notificador;
import parqueadero.pagos.CatalogoMediosPago;
import parqueadero.pagos.MedioPago;
import parqueadero.pagos.ResultadoPago;
import parqueadero.presentacion.ImpresorTiquetes;
import parqueadero.repositorio.RepositorioRegistros;
import parqueadero.salida.Salida;
import parqueadero.tarifa.CalculadorTarifa;
import parqueadero.tarifa.Cobro;

public class ServicioSalidas {

    private final RepositorioRegistros repositorio;
    private final CalculadorTarifa calculador;
    private final CatalogoMediosPago mediosPago;
    private final Caja caja;
    private final ImpresorTiquetes impresor;
    private final Notificador notificador;
    private final Salida salida;

    public ServicioSalidas(RepositorioRegistros repositorio, CalculadorTarifa calculador,
            CatalogoMediosPago mediosPago, Caja caja, ImpresorTiquetes impresor, Notificador notificador,
            Salida salida) {
        this.repositorio = repositorio;
        this.calculador = calculador;
        this.mediosPago = mediosPago;
        this.caja = caja;
        this.impresor = impresor;
        this.notificador = notificador;
        this.salida = salida;
    }

    public void registrarSalida(String identificador, LocalDateTime hora, String nombreMedioPago) {
        Optional<Registro> encontrado = repositorio.buscarActivo(identificador);
        if (encontrado.isEmpty()) {
            salida.linea("No se encontro el vehiculo " + identificador);
            salida.lineaVacia();
            return;
        }
        Registro registro = encontrado.get();

        Optional<MedioPago> medio = mediosPago.buscar(nombreMedioPago);
        if (medio.isEmpty()) {
            salida.linea("Medio de pago no valido: " + nombreMedioPago);
            salida.lineaVacia();
            return;
        }

        Cobro cobro = calculador.calcular(registro, hora);
        ResultadoPago pago = medio.get().procesar(cobro.valor());
        caja.registrar(medio.get(), pago.monto());
        registro.cliente.pagar(pago.monto());

        registro.horaSalida = hora;
        registro.horas = cobro.horas();
        registro.valor = pago.monto();
        registro.medioPago = medio.get().getNombre();
        registro.referencia = pago.referencia();
        registro.activo = false;

        impresor.imprimirSalida(registro);
        notificador.notificar(registro.cliente, "Salida registrada",
                "Su vehiculo " + registro.identificador + " salio a las " + hora.toLocalTime() + ".");
        salida.lineaVacia();
    }
}