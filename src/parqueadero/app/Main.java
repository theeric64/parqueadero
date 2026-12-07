package parqueadero.app;

import java.time.LocalDateTime;
import java.util.List;

import parqueadero.modelo.Bicicleta;
import parqueadero.modelo.Camioneta;
import parqueadero.modelo.Carro;
import parqueadero.modelo.Cliente;
import parqueadero.modelo.ClienteEstudiante;
import parqueadero.modelo.ClienteMensualidad;
import parqueadero.modelo.Moto;
import parqueadero.caja.Caja;
import parqueadero.notificacion.Notificador;
import parqueadero.notificacion.NotificadorCorreo;
import parqueadero.pagos.CatalogoMediosPago;
import parqueadero.pagos.PagoDaviplata;
import parqueadero.pagos.PagoEfectivo;
import parqueadero.pagos.PagoNequi;
import parqueadero.pagos.PagoTarjeta;
import parqueadero.presentacion.ImpresorReportes;
import parqueadero.presentacion.ImpresorTiquetes;
import parqueadero.repositorio.RepositorioMemoria;
import parqueadero.repositorio.RepositorioRegistros;
import parqueadero.roles.Administrador;
import parqueadero.roles.Taquillero;
import parqueadero.salida.Salida;
import parqueadero.salida.SalidaConsola;
import parqueadero.servicio.ServicioCaja;
import parqueadero.servicio.ServicioEntradas;
import parqueadero.servicio.ServicioPromociones;
import parqueadero.servicio.ServicioReportes;
import parqueadero.servicio.ServicioSalidas;
import parqueadero.tarifa.CalculadorTarifa;

public class Main {

    public static void main(String[] args) {
        Salida salida = new SalidaConsola();
        RepositorioRegistros repositorio = new RepositorioMemoria();
        Notificador notificador = new NotificadorCorreo(salida);
        ImpresorTiquetes impresorTiquetes = new ImpresorTiquetes(salida);
        ImpresorReportes impresorReportes = new ImpresorReportes(salida);
        CatalogoMediosPago mediosPago = new CatalogoMediosPago(
                List.of(new PagoEfectivo(), new PagoTarjeta(), new PagoNequi(), new PagoDaviplata()));
        Caja caja = new Caja(mediosPago);

        Taquillero taquillero = new Taquillero("Pedro",
                new ServicioEntradas(repositorio, impresorTiquetes, salida),
                new ServicioSalidas(repositorio, new CalculadorTarifa(), mediosPago, caja, impresorTiquetes, notificador, salida));
        Administrador administrador = new Administrador("Laura",
                new ServicioCaja(caja, impresorReportes),
                new ServicioReportes(repositorio, impresorReportes,
                        List.of(Carro.TIPO, Moto.TIPO, Bicicleta.TIPO, Camioneta.TIPO)),
                new ServicioPromociones(repositorio, notificador, salida));

        Cliente ana = new Cliente("Ana Gomez", "ana@correo.com");
        Cliente luis = new ClienteEstudiante("Luis Rios", null);
        Cliente marta = new ClienteMensualidad("Marta Lopez", "marta@correo.com");
        Cliente jorge = new Cliente("Jorge Perez", null);

        taquillero.registrarEntrada(new Carro("ABC123"), ana, LocalDateTime.of(2026, 11, 27, 8, 0));
        taquillero.registrarEntrada(new Moto("XYZ98F"), luis, LocalDateTime.of(2026, 11, 27, 8, 15));
        taquillero.registrarEntrada(new Bicicleta("B-07"), luis, LocalDateTime.of(2026, 11, 27, 8, 30));
        taquillero.registrarEntrada(new Carro("DEF456"), marta, LocalDateTime.of(2026, 11, 27, 9, 0));
        taquillero.registrarEntrada(new Carro("GHI789"), jorge, LocalDateTime.of(2026, 11, 27, 9, 10));

        taquillero.registrarSalida("ABC123", LocalDateTime.of(2026, 11, 27, 10, 20), "EFECTIVO");
        taquillero.registrarSalida("XYZ98F", LocalDateTime.of(2026, 11, 27, 9, 0), "NEQUI");
        taquillero.registrarSalida("B-07", LocalDateTime.of(2026, 11, 27, 12, 0), "TARJETA");
        taquillero.registrarSalida("DEF456", LocalDateTime.of(2026, 11, 27, 17, 0), "EFECTIVO");
        taquillero.registrarSalida("ZZZ000", LocalDateTime.of(2026, 11, 27, 17, 5), "EFECTIVO");

        taquillero.registrarEntrada(new Camioneta("JKL321"), jorge, LocalDateTime.of(2026, 11, 27, 13, 0));
        taquillero.registrarSalida("JKL321", LocalDateTime.of(2026, 11, 27, 15, 30), "DAVIPLATA");

        administrador.cerrarCaja();
        administrador.generarReporteMensual();
        administrador.enviarCorreoPromocional("Este fin de semana la primera hora es gratis.");
    }
}