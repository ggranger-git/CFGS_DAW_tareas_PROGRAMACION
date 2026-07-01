package tarea06;

/**
 * Clase que representa un dispositivo que tiene la <strong>capacidad de volar</strong>.
 * Los objetos de esta clase permiten almacenar y gestionar la información relativa al estado del dispositivo y la información de su desplazamiento.
 * La clase también posee información general (estática) como el numero de dispositivos creados
 * @author Guillermo Granger Regueraú
 */
public abstract class DispositivoVolador implements Desplazable {
    
    // ------------------------------------------------------------------------
    // Atributos estáticos públicos (inmutables)
    // Pueden ser accedidos desde cualquier caso
    // ------------------------------------------------------------------------
    /**
     * Modelo por defecto: {@value MODELO_DEFECTO}
     */
    public static final String MODELO_DEFECTO = "Dispositivo Generico";
    
    /**
     * Tipo de motor por defecto: {@value TIPO_MOTOR_DEFECTO}
     */
    public static final String TIPO_MOTOR_DEFECTO = "Electrico";
    
    /**
     * Altitud máxima por defecto: {@value ALTITUD_MAXIMA} metros
     */
    public static final double ALTITUD_MAXIMA = 50.0;   // altura máxima en metros
    
    /**
     * Rango de operación por defecto: {@value RANGO_OPERACION}
     */
    public static final int RANGO_OPERACION = 100;    // distancia máxima que tiene de cobertura (en puntos de coordenadas)
     
           
    // ------------------------------------------------------------------------
    // Atributos estáticos privados (mutables)
    // No dependen de instancias de objetos particulares y sólo pueden 
    // modificarse desde la propia clase
    // ------------------------------------------------------------------------
    private static int numDispositivos = 0; //Número de dispositivos creados hasta ese momento

    // ------------------------------------------------------------------------
    // Atributos de objeto inmutables (privados)
    // Representan el estado del objeto pero no pueden cambiar su valor
    // ------------------------------------------------------------------------
    private final String modelo;
    private final String tipoMotor;
    
    // ------------------------------------------------------------------------
    // Atributos de objeto variables (privados)
    // Representan el estado del objeto y pueden cambiar su valor
    // ------------------------------------------------------------------------
    protected double altitudActual;
    protected int posicionX;
    protected int posicionY;
    
    // =========================
    //     Constructores
    // =========================
    /**
     * Constructor con 2 parámetros. Crea un objeto
     * <code>DispositivoVolador</code> y almacena los datos básicos del dispositivo
     * (<b>modelo</b> y <b>tipoMotor</b>)
     * @param modelo modelo del dispositivo: "D-01", "H-02"
     * @param tipoMotor tipo de motor del dispositivo: "Electrico", "Combustion" o "Hibrido"
     * @throws NullPointerException Si alguno de los parámetros es nulo
     * @throws IllegalArgumentException Si alguno de los parámetros no es válido
     */
    public DispositivoVolador(String modelo, String tipoMotor) throws NullPointerException, IllegalArgumentException {
        if(modelo == null){
            throw new NullPointerException("El modelo del dispositivo no puede ser nulo.");
        }
        if(modelo.equals("")){
            throw new IllegalArgumentException("El modelo del dispositivo no puede estar vacío.");
        }
        if(tipoMotor == null){
            throw new NullPointerException("El tipo de motor no puede ser nulo.");
        }
        if(tipoMotor.equals("")){
            throw new IllegalArgumentException("El tipo de motor no puede estar vacío.");
        }
        if(tipoMotor.equals("Electrico") || tipoMotor.equals("Combustion") || tipoMotor.equals("Hibrido")){
            this.tipoMotor = tipoMotor;
        }else{
            this.tipoMotor = DispositivoVolador.TIPO_MOTOR_DEFECTO;
        }
        this.modelo = modelo;
        this.altitudActual = 0.0;
        this.posicionX = 0;
        this.posicionY = 0;
        DispositivoVolador.numDispositivos++;
    }
    
    /**
     * Constructor sin parámetros. Crea un objeto
     * <code>DispositivoVolador</code> con los parámetros por defecto
     */
    public DispositivoVolador() {
        // Se utiliza el constructor con 2 parámetros y recibe los valores por defecto
        this(DispositivoVolador.MODELO_DEFECTO, DispositivoVolador.TIPO_MOTOR_DEFECTO);
    }

    // =========================
    //     Getters y Setters
    // =========================
    /**
     * Devuelve el modelo del dispositivo
     * @return String modelo del dispositivo
     */
    public String getModelo() {
        return this.modelo;
    }

    /**
     * Devuelve el tipo de motor del dispositivo
     * @return String tipo de motor del dispositivo
     */
    public String getTipoMotor() {
        return this.tipoMotor;
    }

    /**
     * Devuelve la altitud actual del dispositivo
     * @return double altitud actual del dispositivo
     */
    public double getAltitudActual() {
        return this.altitudActual;
    }
    
    /**
     * Devuelve la posición en el eje X del dispositivo
     * @return int posición en el ejer X del dispositivo
     */
    public int getPosicionX() {
        return this.posicionX;
    }

    /**
     * Devuelve la posición en el eje Y del dispositivo
     * @return int posición en el ejer Y del dispositivo
     */
    public int getPosicionY() {
        return this.posicionY;
    }
    
    /**
     * Devuelve el total de dispositivos creados
     * @return int total de dispositivos creados
     */
    public static int getNumDispositivos() {
        return DispositivoVolador.numDispositivos;
    }

    /**
     * Modifica la altitud actual del dispositivo
     * @param altitudActual Altitud actual del dispositivo
     */
    public void setAltitudActual(double altitudActual) {
        if (altitudActual < 0.0 || altitudActual > DispositivoVolador.ALTITUD_MAXIMA) {
            // La altitud introducida no es correcta, asignamos la altitud inicial
            this.altitudActual = 0.0;
        } else {
            // Se asigna la altitud
            this.altitudActual = altitudActual;
        }
    }
    
    /**
     * Modifica la posición en el eje X del dispositivo
     * @param posicionX posición en el eje X del dispositivo
     */
    public void setPosicionX(int posicionX) {
        if (posicionX < -DispositivoVolador.RANGO_OPERACION || posicionX > DispositivoVolador.RANGO_OPERACION) {
            // La posicionX introducida no es correcta, volvemos al origen
            this.posicionX = 0;
        } else {
            // Se asigna la posicionX
            this.posicionX = posicionX;
        }
    }

    /**
     * Modifica la posición en el eje Y del dispositivo
     * @param posicionY posición en el eje Y del dispositivo
     */
    public void setPosicionY(int posicionY) {
        if (posicionY < -DispositivoVolador.RANGO_OPERACION || posicionY > DispositivoVolador.RANGO_OPERACION) {
            // La posicionY introducida no es correcta, volvemos al origen
            this.posicionY = 0;
        } else {
            // Se asigna la posicionY
            this.posicionY = posicionY;
        }
    }


    // =========================
    //      Métodos de acción
    // =========================
    //Método de acción relacionado con la interfaz Desplazable
    
    @Override
    public void desplazar(int desplazamientoX, int desplazamientoY) throws IllegalStateException {
        if ((this.getPosicionX() + desplazamientoX) < -DispositivoVolador.RANGO_OPERACION || (this.getPosicionX() + desplazamientoX) > DispositivoVolador.RANGO_OPERACION) {
            throw new IllegalStateException("El dispositivo se ha intentado desplazar fuera de su rango de operación en el eje X.");
        }
        if ((this.getPosicionY() + desplazamientoY) < -DispositivoVolador.RANGO_OPERACION || (this.getPosicionY() + desplazamientoY) > DispositivoVolador.RANGO_OPERACION) {
            throw new IllegalStateException("El dispositivo se ha intentado desplazar fuera de su rango de operación en el eje Y.");
        }
        this.setPosicionX(this.getPosicionX() + desplazamientoX);
        this.setPosicionY(this.getPosicionY() + desplazamientoY);
    }
    
    
    /**
     * Calcula el consumo del dispositivo según la distancia recorrida y el tipo de motor que tiene
     * @param distanciaRecorrida distancia recorrida por el dispositivo
     * @return double consumo del dispositivo
     * @throws IllegalArgumentException Si la distancia recorrida es negativa
     * @throws IllegalStateException Si el tipo de motor del dispositivo es incorrecto
     */
    public double calcularConsumo(int distanciaRecorrida) throws IllegalArgumentException, IllegalStateException {
        double consumo;
        if(distanciaRecorrida < 0){
            throw new IllegalArgumentException("La distancia recorrida no puede ser negativa.");
        }
        switch(this.getTipoMotor()){
            case "Electrico":   
                consumo = distanciaRecorrida * 1.2;
                break;
            case "Combustion":
                consumo = distanciaRecorrida * 2.0;
                break;
            case "Hibrido":
                consumo = distanciaRecorrida * 1.5;
                break;
            default:
                throw new IllegalStateException("Tipo de motor incorrecto.");
        }
        return consumo;
    }
    
    // =========================
    // Método Abstracto (sin implementación)
    // =========================
    /**
     * Método abstracto. Realiza el mantenimiento del DispositivoVolador
     * Con este método comprobaremos cómo en tiempo de ejecución se establece la ligadura dinámica
     */    
    public abstract void realizarMantenimiento();
    
    // =========================
    //      Método toString()
    // =========================
    /**
     * Devuelve el estado actual del objeto en un mensaje formateado en un tipo String
     * @return String estado actual del objeto
     */
    @Override
    public String toString() {
        return String.format("Modelo=%s, Tipo de motor=%s, Altitud=%.2f metros, Posicion en X=%d, Posicion en Y=%d",
        this.getModelo(),
        this.getTipoMotor(),               
        this.getAltitudActual(),
        this.getPosicionX(),
        this.getPosicionY());
    }

   
    
}