package parqueadero.repositorio;

import java.util.List;
import java.util.Optional;

import parqueadero.modelo.Registro;
import parqueadero.modelo.TipoVehiculo;

public interface RepositorioRegistros {

    void guardar(Registro registro);

    Optional<Registro> buscarActivo(String identificador);

    int contarActivosPorTipo(TipoVehiculo tipo);

    List<Registro> listar();
}