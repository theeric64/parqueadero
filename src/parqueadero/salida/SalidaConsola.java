package parqueadero.salida;

public class SalidaConsola implements Salida {

    @Override
    public void linea(String texto) {
        System.out.println(texto);
    }
}