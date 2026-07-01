package tarea1;
import java.util.Scanner;

/**
 * Ejercicio 1. Cálculo de expresiones físicas/matemáticas.
 * 
 * @author Granger Reguera Guillermo
 */
public class Ejercicio1 {
    
    // Definicion del enum que contiene los nombres de las expresiones a calcular
    public enum Expresiones {OPERACION, FUERZA_PESO, NUMERO_VUELTAS, AREA_CIRCULO};
    
   

    public static void main(String[] args) {
        
        //----------------------------------------------
        //          Declaración de variables 
        //----------------------------------------------
        // Constantes
         
        final float GRAVEDAD = 9.8f;
        final double PI = 4 * (1 - 1.0/3 + 1.0/5 - 1.0/7 + 1.0/9);
        
        // Variables de entrada
        
        //Para el apartado 1
        int x;
        //Para el apartado 2
        int masa;
        //Para el apartado 3
        int tiempo;
        float frequencia;
        //Para el apartado 4
        float radio;
        
        // Variables de salida
        
        double operacion;    //para almacenar el resultado de la operación
        double fuerzaPeso;   //para la fuerza peso
        int numVueltas;      //para el número de vueltas
        double areaCirculo;  //para el área del círculo

        // Variables auxiliares
        
        
        // Clase Scanner para petición de datos de entrada
      
        Scanner teclado = new Scanner(System.in);

        //----------------------------------------------
        //                Entrada de datos 
        //----------------------------------------------
        
        //Se muestra la cabecera
        System.out.println("CÁLCULO EXPRESIONES FÍSICAS/MATEMÁTICAS");
        System.out.println("---------------------------------------");
        
        //Se solicitan los datos que asignaremos a las variables
        System.out.print("Introduce el valor de x: ");
        x = teclado.nextInt();
        System.out.print("Introduce la masa (kg): ");
        masa = teclado.nextInt();
        System.out.print("Introduce el tiempo (s): ");
        tiempo = teclado.nextInt();
        System.out.print("Introduce la frequencia (hz): ");
        frequencia = teclado.nextFloat(); 
        System.out.print("Introduce el radio del círculo (m): ");
        radio = teclado.nextFloat();           
        
        
        //----------------------------------------------
        //                 Procesamiento 
        //----------------------------------------------
       
        //apartado 1
        operacion = (x + x/4.0) / (6.0 - x/2.0);
        
        //apartado 2
        fuerzaPeso = masa * GRAVEDAD;
        
        //apartado 3
        numVueltas = (int)(tiempo * frequencia); //Realizamos un casting para pasar a entero el resultado obtenido 
        
        ///apartado 4
        areaCirculo = radio * radio * PI;
        
        
        //----------------------------------------------
        //              Salida de resultados 
        //----------------------------------------------

        //Se muestra la cabecera
        System.out.println();
        System.out.println("RESULTADOS");
        //Se muestran los resultados
        System.out.println("----------");
        
        System.out.println(Expresiones.OPERACION + ": " + operacion);
        System.out.println(Expresiones.FUERZA_PESO + ": " + fuerzaPeso);
        System.out.println(Expresiones.NUMERO_VUELTAS + ": " + numVueltas);
        System.out.println(Expresiones.AREA_CIRCULO + ": " + areaCirculo);
        
        
    }
}