package parqueadero.roles;

import parqueadero.servicio.ServicioCaja;
import parqueadero.servicio.ServicioPromociones;
import parqueadero.servicio.ServicioReportes;

public class Administrador implements OperacionesAdministracion {

    private final String nombre;
    private final ServicioCaja caja;
    private final ServicioReportes reportes;
    private final ServicioPromociones promociones;

    public Administrador(String nombre, ServicioCaja caja, ServicioReportes reportes,
            ServicioPromociones promociones) {
        this.nombre = nombre;
        this.caja = caja;
        this.reportes = reportes;
        this.promociones = promociones;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public void cerrarCaja() {
        caja.cerrarCaja();
    }

    @Override
    public void generarReporteMensual() {
        reportes.generarReporteMensual();
    }

    @Override
    public void enviarCorreoPromocional(String mensaje) {
        promociones.enviarCorreoPromocional(mensaje);
    }
}