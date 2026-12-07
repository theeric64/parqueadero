package parqueadero.modelo;

import java.time.LocalDateTime;

public class Registro {

    public String identificador;
    public TipoVehiculo tipo;
    public Cliente cliente;
    public LocalDateTime horaEntrada;
    public LocalDateTime horaSalida;
    public long horas;
    public double valor;
    public String medioPago;
    public String referencia = "";
    public boolean activo;
}