package tarea06;

/**
 * Interfaz que ofrece a un <code>DispositivoVolador</code> la capacidad de repartir
 * @author Guillermo Granger Reguera
 */
public interface Repartible {
    /**
     * Método que permite cargar paquetes en un <code>DronReparto</code>
     * @param paquetes - número de paquetes a cargar
     * @throws IllegalArgumentException
     * @throws IllegalStateException
     */
    public void cargar(int paquetes) throws IllegalArgumentException, IllegalStateException;
    /**
     * Método que permite repartir paquetes en un <code>DronReparto</code>
     * @param paquetes - número de paquetes a repartir
     * @throws IllegalArgumentException
     * @throws IllegalStateException
     */
    public void repartir (int paquetes) throws IllegalArgumentException, IllegalStateException;
    
}