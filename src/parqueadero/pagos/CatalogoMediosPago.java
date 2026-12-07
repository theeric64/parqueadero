package parqueadero.pagos;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class CatalogoMediosPago {

    private final Map<String, MedioPago> medios = new LinkedHashMap<>();

    public CatalogoMediosPago(List<MedioPago> mediosDisponibles) {
        for (MedioPago medio : mediosDisponibles) {
            medios.put(medio.getNombre(), medio);
        }
    }

    public Optional<MedioPago> buscar(String nombre) {
        return Optional.ofNullable(medios.get(nombre));
    }

    public Collection<MedioPago> todos() {
        return medios.values();
    }
}