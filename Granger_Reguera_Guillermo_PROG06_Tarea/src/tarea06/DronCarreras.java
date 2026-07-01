package tarea06;

/**
 * Clase que representa un dron que tiene la capacidad de <strong>competir en carreras</strong>.
 * Los objetos de esta clase permiten almacenar y gestionar la información relativa al estado del dron y la información de su aceleración.
 * La clase también posee información general (estática) como el numero de dispositivos creados
 * @author Guillermo Granger Reguera
 */
public final class DronCarreras extends DispositivoVolador {
        

    // ------------------------------------------------------------------------
    // Atributos estáticos públicos (inmutables)
    // Pueden ser accedidos desde fuera de la clase
    // ------------------------------------------------------------------------
    /**
     * Factor de aceleración: {@value FACTOR_ACELERACION}
     */
    public static final double FACTOR_ACELERACION = 1.5;
    
    // ------------------------------------------------------------------------
    // Atributo de objeto inmutable (privado)
    // Representa el estado del objeto pero no puede cambiar su valor
    // ------------------------------------------------------------------------
    private final double AceleracionMaxima;
    
    // ------------------------------------------------------------------------
    // Atributo estático privado (mutable)
    // No depende de instancias de objetos particulares y sólo puede
    // modificarse desde la propia clase
    // ------------------------------------------------------------------------
    private static int NumDronesCarreras;
    
    // =========================
    //     Constructor
    // =========================
    /**
     * 
     * @param modelo - modelo del dron: "D-01", "H-02"
     * @param tipoMotor - tipo de motor del dron: "Electrico", "Combustion" o "Hibrido"
     * @param aceleracionMaxima - aceleración máxima que soporta el DronCarreras
     * @throws IllegalArgumentException - Si alguno de los parámetros no es válido 
     */
    public DronCarreras(String modelo, String tipoMotor, double aceleracionMaxima) throws IllegalArgumentException {
        super(modelo, tipoMotor);
        //Se comprueba que la aceleracionMaxima no sea negativa
        if (aceleracionMaxima < 0){
            throw new IllegalArgumentException ("La aceleración máxima no puede ser negativa");
        }
        this.AceleracionMaxima = aceleracionMaxima;
        //Se incrementa el contador
        DronCarreras.NumDronesCarreras++;
    }

    
    // =========================
    //     Getters y Setters
    // =========================
    /**
     * Devuelve AceleracionMaxima
     * @return double AceleracionMaxima
     */
    public double getAceleracionMaxima() {
        return this.AceleracionMaxima;
    }
    
    /**
     * Devuelve NumDronesCarreras
     * @return int NumDronesCarreras
     */
    public static int getNumDronesCarreras() {
        return NumDronesCarreras;
    }
    
    
    // =========================
    //      Métodos de acción
    // =========================
    @Override
    public double calcularConsumo(int distanciaRecorrida) throws IllegalArgumentException, IllegalStateException {
        //Consumo obtenido a través de la llamada al método definido en DispositivoVolador
        double consumoBase = super.calcularConsumo(distanciaRecorrida);
        //Producto entre la aceleración máxima del dron y el factor de aceleración.
        double consumoExtra = this.getAceleracionMaxima() * DronCarreras.FACTOR_ACELERACION;
        //Se devuelve el consumo mas el consumo extra
        return consumoBase + consumoExtra;
    }
    
    // =========================
    // Método Abstracto (sobrescrito)
    // =========================
    @Override
    public void realizarMantenimiento() {
        System.out.printf("Realizando mantenimiento del dron con modelo %s: calibración de hélices, aerodinámica, motor...",
                this.getModelo());
    }
    
    // =========================
    //      Método toString()
    // =========================

    @Override
    public String toString() {
        String adicional = String.format(", Aceleración máxima: %.2f", this.getAceleracionMaxima());
        
        return super.toString()+adicional;
    } 
    
}