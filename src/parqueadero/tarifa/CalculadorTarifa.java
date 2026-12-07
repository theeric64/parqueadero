package parqueadero.tarifa;

import java.time.Duration;
import java.time.LocalDateTime;

import parqueadero.modelo.Registro;

public class CalculadorTarifa {

    public Cobro calcular(Registro registro, LocalDateTime hora) {
        long minutos = Duration.between(registro.horaEntrada, hora).toMinutes();
        long horas = minutos / 60;
        if (minutos % 60 != 0) {
            horas = horas + 1;
        }

        double tarifaBase = registro.tipo.valorPor(horas);
        double valor = registro.cliente.calcularValor(tarifaBase);

        return new Cobro(horas, valor);
    }
}