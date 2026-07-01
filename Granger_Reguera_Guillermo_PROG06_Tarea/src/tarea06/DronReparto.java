package tarea06;

/**
 * Clase que representa un dron que tiene la capacidad de <strong>repartir
 * paquetes</strong>. Los objetos de esta clase permiten almacenar y gestionar
 * la información relativa al estado del dron y la información de su capacidad.
 * La clase también posee información general (estática) como el numero de
 * dispositivos creados
 *
 * @author Guillermo Granger Reguera
 */
public final class DronReparto extends DispositivoVolador implements Repartible {

    // ------------------------------------------------------------------------
    // Atributo de objeto inmutable (privado)
    // Representa el estado del objeto pero no puede cambiar su valor
    // ------------------------------------------------------------------------
    private final int capacidadMaxima;

    // ------------------------------------------------------------------------
    // Atributo de objeto variable (privado)
    // Representa el estado del objeto y puede cambiar su valor
    // ------------------------------------------------------------------------
    private int capacidad;

    // ------------------------------------------------------------------------
    // Atributo estático privado (mutable)
    // No depende de instancias de objetos particulares y sólo puede
    // modificarse desde la propia clase
    // ------------------------------------------------------------------------
    /**
     * Número de drones de reparto creados
     */
    private static int NumDronesReparto;

    // =========================
    //     Constructor
    // =========================
    /**
     * Constructor con 3 parámetros. Crea un objeto DronReparto y almacena los datos básicos del dron (modelo, tipoMotor y capacidadMaxima)
     * @param modelo - modelo del dron: "D-01", "H-02"
     * @param tipoMotor - tipo de motor del dron: "Electrico", "Combustion" o "Hibrido"
     * @param capacidadMaxima - número máximo de paquetes que puede soportar el dron
     * @throws IllegalArgumentException - Si la capacidad maxima es negativa
     */
    public DronReparto(String modelo, String tipoMotor, int capacidadMaxima) throws IllegalArgumentException {
        //Los dos primeros parametros se le pasan al constructor de dos parametros de la clase DispositivoVolador
        super(modelo, tipoMotor);
        if (capacidadMaxima < 0) {
            throw new IllegalArgumentException ("La capacidad máxima no puede ser negativa");
        }
        this.capacidadMaxima = capacidadMaxima;
        DronReparto.NumDronesReparto++;
        
    }
    

    // =========================
    //     Getters y Setters
    // =========================
    /**
     * Devuelve la capacidad máxima del dron
     * @return int capacidad máxima del dron
     */
    public int getCapacidadMaxima() {
        return this.capacidadMaxima;
    }
    /**
     * Devuelve la capacidad actual del dron
     * @return int capacidad actual del dron
     */
    public int getCapacidad() {
        return this.capacidad;
    }
    
    /**
     * Devuelve el número de drones de reparto creados
     * @return int número de drones de reparto creados
     */
    public static int getNumDronesReparto() {
        return DronReparto.NumDronesReparto;
    }

    /**
     * Establece la capacidad actual del dron
     * @param capacidad - capacidad actual del dron
     */
    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    
    
    
    // =========================
    //      Métodos de acción
    // =========================
    @Override
    public void cargar(int paquetes) throws IllegalArgumentException, IllegalStateException {
        
        if (paquetes < 1) {
            throw new IllegalArgumentException ("No se puede cargar: El mínimo de paquetes a cargar es 1");
        }
        if (this.getCapacidad() + paquetes > this.getCapacidadMaxima()) {
            throw new IllegalStateException ("No se puede cargar: Se excede la capacidad máxima del dron.");
        }
        this.setCapacidad(this.getCapacidad() + paquetes);

    }

    @Override
    public void repartir(int paquetes) throws IllegalArgumentException, IllegalStateException {
        if (paquetes < 1) {
            throw new IllegalArgumentException ("No se puede repartir: El mínimo de paquetes a repartir es 1.");
        }
        if (paquetes > this.getCapacidad()){
            throw new IllegalStateException ("No se puede repartir: Se quieren repartir más paquetes de los disponibles.");
        }
        this.setCapacidad(this.getCapacidad() - paquetes);
    }
    
    @Override
    public void desplazar(int desplazamientoX, int desplazamientoY) throws IllegalStateException {
                
        if (this.getCapacidad() <= 0) {
            throw new IllegalStateException("El dron de reparto no se puede desplazar ya que no tiene carga.");
        }
        //Si el dron tiene carga se procede al desplazamiento normal
        super.desplazar(desplazamientoX, desplazamientoY);
    }
    
    // =========================
    // Método Abstracto (sobrescrito)
    // =========================
    @Override
    public void realizarMantenimiento() {
        System.out.printf("Realizando mantenimiento del dron con modelo %s: revisión de garras, compartimiento, estabilidad...",
                this.getModelo());
    }
    
    // =========================
    //      Método toString()
    // =========================
    
    @Override
    public String toString() {
        String adicional = String.format(", Capacidad: %d", this.getCapacidad());
        
        return super.toString()+adicional;
    }    
}
