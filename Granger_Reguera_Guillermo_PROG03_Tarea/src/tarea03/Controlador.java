package tarea03;
import libtarea3.Velero;

// ------------------------------------------------------------
//                   Clase Controlador
// ------------------------------------------------------------
/**
 * <p>
 * Clase que representa al <strong>controlador</strong>,
 * que será la clase que utilizaremos y donde se escribirán las diferentes 
 * operaciones en veleros que se nos pide en el enunciado de la tarea.
 * </p>
 * @author Guillermo Granger Reguera
 * 
 * NOTAS
 * 
 * Se ha elegido la opcion de no usar variables para almacenar el resultado de los metodos.
 * Se ha añadido un control adicional al requerido en la tarea para que un barco no
 * pueda modificar el rumbo si no esta navegando. Para no saturar el codigo no se ha 
 * realizado dicha comprobacion tambien antes de parar la navegacion.
 */
public class Controlador {

    public static void main(String[] args) {

        //----------------------------------------------
        //          Declaración de variables 
        //----------------------------------------------

        //Se declaran 4 variables del tipo Objeto Velero
        Velero velero1, velero2, velero3, veleroIncorrecto;
        
        //----------------------------------------------
        //          Creación de objetos
        //----------------------------------------------
        
        System.out.println("-------------------------");
        System.out.println("--- Creando Veleros -----");
        System.out.println("-------------------------");
        System.out.println("");
        System.out.println("Creando veleros con datos correctos...");
        

        // Instanciar los tres veleros correctos: velero1, velero2 y velero3
        
        //velero1 creado con el constructor por defecto.
        velero1 = new Velero();
        //velero2 creado con los parámetros nombre Poseidón, número de mástiles 3 y número de tripulantes 6.
        velero2 = new Velero("Poseidón", 3, 6);
        //velero3 creado con los parámetros nombre Atlántico, número de mástiles 3 y número de tripulantes 5.
        velero3 = new Velero("Atlántico", 3, 5);
        
        System.out.println("**Veleros creados correctamente**");
        System.out.println("");
        
        // Intentar instanciar el cuarto velero (incorrecto): veleroIncorrecto
        
        System.out.println("Creando veleros con datos incorrectos/nulos...");
        
        //veleroIncorrecto El nombre se establecerá como nulo (null).
        try{
            veleroIncorrecto = new Velero(null, 3 , 1);  
        }catch(NullPointerException exc1){
            System.out.printf("Error: %s",exc1.getMessage());
        }
        
        //veleroIncorrecto El número de mástiles se establecerá a un valor incorrecto: número negativo -5.
        try{
            veleroIncorrecto = new Velero("ElSinMastil", -5 , 1); 
        }catch(IllegalArgumentException exc2){
            System.out.printf("Error: %s", exc2.getMessage());
        }
        
        //----------------------------------------------
        //   Inicio de la secuencia de instrucciones
        //----------------------------------------------
        
        System.out.println("");
        System.out.println("--------------------------------");
        System.out.println("-- Secuencia de instrucciones --");
        System.out.println("--------------------------------");
        System.out.println("");
        
        // velero1 inicia su navegación con velocidad 10, rumbo ceñida, patrón Carlos Ruiz y tripulación 0
        velero1.iniciarNavegacion(10, "ceñida", "Carlos Ruiz", 0);
        System.out.println("El velero1 ha iniciado su navegación.");
        
        // velero2 inicia su navegación con velocidad 15, rumbo empopada, patrón Laura Gómez y tripulación 4
        velero2.iniciarNavegacion(15, "empopada", "Laura Gómez", 4);
        System.out.println("El velero2 ha iniciado su navegación.");
        
        // velero3 inicia su navegación con velocidad 12, rumbo empopada, patrón Pedro Torres y tripulación 2
        velero3.iniciarNavegacion(12, "empopada", "Pedro Torres", 2);
        System.out.println("El velero3 ha iniciado su navegación.");
        
        // Comprobar si el velero1 está navegando  
        System.out.printf("\n¿El velero1 está navegando?: %s", velero1.isNavegando() ? "Si" : "No");
        
        // Mostrar el nombre y el número de mástiles de velero2
        System.out.printf("\nEl nombre del velero2 es: %s",velero2.getNombreBarco());
        System.out.printf("\nEl número de mástiles del velero2 es: %d",velero2.getNumMastiles());
        
        // Mostrar el patrón y la velocidad de navegación de velero3
        System.out.printf("\n\nEl patrón del velero3 es: %s",velero3.getPatron());
        System.out.printf("\nLa velocidad del velero3 es: %d\n",velero3.getVelocidad());

        // Modificar el rumbo de velero1 a empopada y mostrarlo
        // Segun propuesta del foro 3 se hace un check previo con el metodo isNavegando()
        if (velero1.isNavegando()){
            velero1.setRumbo("empopada");
            System.out.printf("\nEl nuevo rumbo del velero1 es: %s",velero1.getRumbo());
        } else {
            System.out.println("El velero debe estar navegando para modificar su rumbo");
        }
        
        // Parar la navegación de velero1 después de 120 minutos
        velero1.pararNavegacion(120);
        System.out.println("\n\nEl velero1 ha parado su navegación.");

        // Mostrar el tiempo total de navegación de velero1
        System.out.printf("Tiempo total de navegación del velero1: %d",velero1.getTiempoTotalNavegacionBarco());

        // Iniciar una regata entre velero2 y velero3
        System.out.println("\n\nIniciando regata...");
        System.out.println(velero2.iniciarRegata(velero3));
        
        // Parar la navegación de velero2 después de 90 minutos
        velero2.pararNavegacion(90);
        System.out.println("El velero2 ha parado su navegación.");
        
        // Parar la navegación de velero3 después de 150 minutos
        velero3.pararNavegacion(150);
        System.out.println("El velero3 ha parado su navegación.");

        //----------------------------------------------
        //   Mostrar información de cada velero
        //----------------------------------------------
        
        System.out.println("");
        System.out.println("------------------------------");
        System.out.println("--- Información de veleros ---");
        System.out.println("------------------------------");
        System.out.println("");
        
        
        //Mostrar toda la información de velero1
        System.out.println(velero1.toString());
        
        //Mostrar toda la información de velero2
        System.out.println(velero2.toString());
        
        //Mostrar toda la información de velero3
        System.out.println(velero3.toString());

        //----------------------------------------------
        //          Llamadas a métodos estáticos
        //----------------------------------------------
        
        System.out.println("");
        System.out.println("-------------------------");
        System.out.println("--- Métodos estáticos ---");
        System.out.println("-------------------------");
        System.out.println("");
        
        // Mostrar el número total de veleros creados
        System.out.printf("Número total de veleros: %d",Velero.getNumBarcos());
        
        // Mostrar el número total de veleros navegando en este momento
        System.out.printf("\nNúmero de veleros navegando: %d",Velero.getNumBarcosNavegando());
        
        // Mostrar el tiempo total de navegación de todos los veleros (en horas)
        System.out.printf("\nTiempo total de navegación de todos los veleros: %.2f\n\n", Velero.getTiempoTotalNavegacion() / 60);

        
    }
}
