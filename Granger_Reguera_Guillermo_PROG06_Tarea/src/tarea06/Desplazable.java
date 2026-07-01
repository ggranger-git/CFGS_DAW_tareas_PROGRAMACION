package tarea06;

/**
 * Interfaz que ofrece a un <code>DispositivoVolador</code> la capacidad de desplazarse
 * @author Guillermo Granger Reguera
 */
public interface Desplazable {

    /**
     * Realiza el desplazamiento del dispositivo en los ejes X e Y.
     * El rango de operación del dispositivo implica el número máximo 
     * de posiciones que se puede alejar en el eje X y en el eje Y respecto del origen, 
     * tanto hacia delante como hacia atrás
     *
     * @param desplazamientoX posiciones que se desplaza en el eje X
     * @param desplazamientoY posiciones que se desplaza en el eje Y
     * @throws IllegalStateException Si el desplazamiento implica salir del
     * rango de operación del dispositivo
     */
    public void desplazar(int desplazamientoX, int desplazamientoY) throws IllegalStateException;

}
