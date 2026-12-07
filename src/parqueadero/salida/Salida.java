package parqueadero.salida;

public interface Salida {

    void linea(String texto);

    default void lineaVacia() {
        linea("");
    }
}