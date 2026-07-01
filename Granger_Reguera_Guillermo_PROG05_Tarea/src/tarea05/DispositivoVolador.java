package tarea05;

// ------------------------------------------------------------
//                   Clase DispositivoVolador
// ------------------------------------------------------------
/**
 * 
 * Clase que representa un dispositivo que tiene la capacidad de volar.
 * @author Guillermo Granger Reguera 
 */
public class DispositivoVolador {
   
    // ------------------------------------------------------------------------
    // Atributos estáticos públicos (inmutables)
    // Pueden ser accedidos desde cualquier caso
    // ------------------------------------------------------------------------

    /**
     * Altitud máxima por defecto: {@value}
     */   
    public static final double ALTITUD_MAXIMA = 50.0;
    /**
     * Rango de operación por defecto: {@value}
     */
    public static final int RANGO_OPERACION = 100;
    /**
     * Modelo por defecto: {@value}
     */
    public static final String MODELO_DEFECTO = "Dispositivo Generico";
    /**
     * Tipo de motor por defecto: {@value}
     */
    public static final String TIPO_MOTOR_DEFECTO = "Electrico";
    
    // ------------------------------------------------------------------------
    // Atributos estáticos privados (mutables)
    // No dependen de instancias de objetos particulares y solo pueden 
    // modificarse desde la propia clase
    // ------------------------------------------------------------------------
    
    private static int numDispositivos = 0; //Aumenta una unidad cada vez que se instancia un objeto DispositivoVolador

    // ------------------------------------------------------------------------
    // Atributos de objeto inmutables (privados)
    // Representan el estado del objeto pero no pueden cambiar su valor
    // ------------------------------------------------------------------------
    
    private final String modelo;       //constante para el modelo
    private final String tipoMotor;    //constante para el tipo de motor
    
    // ------------------------------------------------------------------------
    // Atributos de objeto variables (privados)
    // Representan el estado del objeto y pueden cambiar su valor
    // ------------------------------------------------------------------------

     private double altitudActual;     //almacena la altura actual
     private int posicionX;            //almacena la posición X actual
     private int posicionY;            //almacena la posición Y actual

    // ------------------------------------------------------------------------
    // Constructores de la clase
    // ------------------------------------------------------------------------
    // Constructor con dos parámetros
     
     /**
     * Constructor con 2 parámetros. Crea un objeto DispositivoVolador y almacena los datos básicos del dispositivo (modelo y tipoMotor)
     *
     * @param modelo String
     * @param tipoMotor String
     * @throws NullPointerException El modelo del dispositivo no puede ser nulo
     * @throws IllegalArgumentException El modelo del dispositivo no puede estar vacío
     */
    public DispositivoVolador(String modelo, String tipoMotor) throws NullPointerException, IllegalArgumentException {
        // Validación del parámetro modelo. Que no se reciba null ni vacío
        if (modelo == null) {
            throw new NullPointerException("El modelo del dispositivo no puede ser nulo.");
        }
        if (modelo.equals("")) {  
            throw new IllegalArgumentException("El modelo del dispositivo no puede estar vacío.");
        }

        // Validación del parámetro tipoMotor. Que no se reciba null ni vacío
        if (tipoMotor == null) {
            throw new NullPointerException("El tipo de motor no puede ser nulo.");
        }
        if (tipoMotor.equals("")) {
            throw new IllegalArgumentException("El tipo de motor no puede estar vacío.");
        }

        // Asignación de atributos de objeto una vez chequeados que son correctos
        // Si no es ninguna opción válida de modelo le asignamos el valor por defecto 
        // Tras preguntar en el foro, se comprueba con literales
        if (tipoMotor.equalsIgnoreCase("Electrico") || 
            tipoMotor.equalsIgnoreCase("Combustion") || 
            tipoMotor.equalsIgnoreCase("Hibrido")) {
            this.tipoMotor = tipoMotor; // Si cumple alguna de las condiciones se asigna el parámetro recibido
        } else {
            this.tipoMotor = TIPO_MOTOR_DEFECTO; // En caso contrario le asignamos el valor por defecto 
        }
        this.modelo = modelo;      // El modelo ya se ha chequeado al principio
        this.altitudActual = 0.0;  // Se asigna valor inicial 0
        this.posicionX = 0;        // Se asigna valor inicial 0
        this.posicionY = 0;        // Se asigna valor inicial 0
        
        DispositivoVolador.numDispositivos++; // Aumentamos el contador de dispositivos en el atributo de clase numDispositivos
    }
    
    
    // Constructor por defecto
    
    /**
     * Constructor sin parámetros. 
     * 
     */
    public DispositivoVolador() {
        this(DispositivoVolador.MODELO_DEFECTO, DispositivoVolador.TIPO_MOTOR_DEFECTO); // Lo que hacemos es llamar al constructor anterior pero pasando los parámetros por defecto
    } 
    
    
    // Método fábrica
   
    /**
     * Método fábrica que crea un array de objetos DispositivoVolador, que representa, cada uno de ellos, a un dispositivo
     * @param cantidad
     * @return DispositivoVolador Array de referencias a los dispisitivos
     * @throws IllegalArgumentException Número de dispositivos incorrecto
     */
    public static DispositivoVolador[] crearArrayDispositivos(int cantidad) throws IllegalArgumentException {
    
    if (cantidad < 1 || cantidad > 20) {
        throw new IllegalArgumentException(String.format("Se ha producido un error. Número de dispositivos incorrecto: %s. Debe ser mayor o igual que 1 y menor o igual que 20", cantidad));
    }

    // Creación del array de referencias
    DispositivoVolador[] dispositivosFabrica = new DispositivoVolador[cantidad];

    // Inicialización de cada posición con el constructor por omisión
    for (int i = 0; i < dispositivosFabrica.length; i++) {
        dispositivosFabrica[i] = new DispositivoVolador();
    }

    return dispositivosFabrica; // Devolvemos array de objetos DispositivoVolador
    }
    
    // ------------------------------------------------------------------------
    // Getters (consultan el estado del objeto)
    // ------------------------------------------------------------------------
    // Getters que consultan el estado en un momento dado
    
    /**
     * Devuelve el modelo del dispositivo
     * @return String El modelo del dispositivo
     */
    public String getModelo(){
        return this.modelo;         // Devuelve valor almacenado en la variable del objeto
    } 

    /**
     * Devuelve el tipo de motor del dispositivo
     * @return String El tipo de motor del dispositivo
     */
    public String getTipoMotor(){
        return this.tipoMotor;      // Devuelve valor almacenado en la variable del objeto
    }

    /**
     * Devuelve la altitud actual del dispositivo
     * @return double La altitud actual del dispositivo
     */
    public double getAltitudActual(){
        return this.altitudActual;  // Devuelve valor almacenado en la variable del objeto
    }

    /**
     * Devuelve la posición en el eje X del dispositivo
     * @return int La posición en el eje X del dispositivo
     */
    public int getPosicionX(){
        return this.posicionX;      // Devuelve valor almacenado en la variable del objeto
    }
    
    /**
     * Devuelve la posición en el eje Y del dispositivo
     * @return int La posición en el eje Y del dispositivo
     */
    public int getPosicionY(){
        return this.posicionY;      // Devuelve valor almacenado en la variable del objeto
    }
    
    // Métodos getter estáticos (acceden a los atributos estáticos de la clase)
    
    /**
     * Devuelve el total de dispositivos creados
     * @return int El total de dispositivos creados
     */ 
    public static int getNumDispositivos(){
        return DispositivoVolador.numDispositivos;
     }
    
    // ------------------------------------------------------------------------
    // Setters (modifican el estado del objeto)
    // ------------------------------------------------------------------------
    
    /**
     * Modifica la altitud actual del dispositivo
     * @param altitudActual 
     */
    public void setAltitudActual(double altitudActual){
        if(altitudActual < 0 || altitudActual > DispositivoVolador.ALTITUD_MAXIMA){
            this.altitudActual = 0.0;  // Si no se encuentra dentro de rango lo reseteamos a 0
        } else {
            this.altitudActual = altitudActual; // En caso correcto guardamos el valor recibido
        }
    }
    
    /**
     * Modifica la posición en el eje Y del dispositivo
     * @param posicionX 
     */
    public void setPosicionX (int posicionX){
        if(posicionX >= -DispositivoVolador.RANGO_OPERACION && posicionX <= DispositivoVolador.RANGO_OPERACION){
            this.posicionX = posicionX; // En caso de estar dentro del rango guardamos el valor recibido
        } else {
            this.posicionX = 0;         // Si no se encuentra dentro de rango lo reseteamos a 0  
        }
    }
    
    
    /**
     * Modifica la posición en el eje X del dispositivo
     * @param posicionY 
     */
    public void setPosicionY (int posicionY){
        if(posicionY >= -DispositivoVolador.RANGO_OPERACION && posicionY <= DispositivoVolador.RANGO_OPERACION){
            this.posicionY = posicionY;// En caso de estar dentro del rango guardamos el valor recibido
        } else {
            this.posicionY = 0;        // Si no se encuentra dentro de rango lo reseteamos a 0  
        }
    }
    
    
    // ------------------------------------------------------------------------
    // Métodos de acción (almacenan la lógica y el comportamiento del objeto)
    // ------------------------------------------------------------------------
    
    /**
     * Realiza el desplazamiento del dispositivo en los ejes X e Y
     * @param desplazamientoX
     * @param desplazamientoY
     * @throws IllegalStateException El dispositivo se ha intentado desplazar fuera de su rango de operación
     */
    public void desplazar (int desplazamientoX, int desplazamientoY) throws IllegalStateException {
        if(desplazamientoX >= -DispositivoVolador.RANGO_OPERACION && desplazamientoX <= DispositivoVolador.RANGO_OPERACION){
            this.posicionX += desplazamientoX; // En caso de estar dentro del rango sumamos el desplazamiento X
        } else {
            throw new IllegalStateException("El dispositivo se ha intentado desplazar fuera de su rango de operación en el eje X.");       
        }
        if(posicionY >= -DispositivoVolador.RANGO_OPERACION && posicionY <= DispositivoVolador.RANGO_OPERACION){
            this.posicionY += desplazamientoY; // En caso de estar dentro del rango sumamos el desplazamiento Y
        } else {
            throw new IllegalStateException("El dispositivo se ha intentado desplazar fuera de su rango de operación en el eje Y.");        
        }
    }
    
    
    /**
     * Calcula el consumo del dispositivo según la distancia recorrida y el tipo de motor que tiene
     * @param distanciaRecorrida
     * @return double El consumo según el tipo de motor
     * @throws IllegalArgumentException La distancia recorrida no puede ser negativa
     * @throws IllegalStateException Tipo de motor incorrecto
     */
    public double calcularConsumo (int distanciaRecorrida) throws IllegalArgumentException, IllegalStateException {
        if (distanciaRecorrida < 0){  // Controlamos si la distancia recibida es un valor negativo
            throw new IllegalArgumentException("La distancia recorrida no puede ser negativa.");
        }
        double consumo = 0.0;         // En consumo guardaremos el cálculo según el parámetro recibido
        switch (this.getTipoMotor()){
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
                throw new IllegalStateException("Tipo de motor incorrecto."); // Si no es una de las 3 opciones lanzamos excepcion
        }
        return consumo;
    }
    
    
    // ------------------------------------------------------------------------
    // Método toString (imprime el estado del objeto)
    // ------------------------------------------------------------------------
    
    /**
     * Devuelve el estado actual del objeto en un mensaje formateado en un tipo String
     * @return String Estado actual del objeto en un mensaje formateado en un tipo String
     */
    @Override
    public String toString(){
        return String.format("[Modelo=%s, Tipo de motor=%s, Altitud=%.1f metros, Posicion en X=%d, Posicion en Y=%d]", 
                             this.getModelo(),
                             this.getTipoMotor(),
                             this.getAltitudActual(),
                             this.getPosicionX(),
                             this.getPosicionY());
    }
    
}