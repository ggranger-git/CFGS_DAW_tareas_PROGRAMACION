package tarea1;
import java.util.Scanner;

/**
 * Ejercicio 2. Uso de cadenas.
 *
 * @author Granger Reguera Guillermo
 */

public class Ejercicio2 {

    public static void main(String[] args) {

        //----------------------------------------------
        //          Declaración de variables 
        //----------------------------------------------
        // Constantes
        
        final String CADENA_ORIGINAL = " Don Quijote de la Mancha "; //No va a modificarse nunca
         
        // Variables de entrada
        
        String letraGrupo; //La leeremos desde el teclado Scanner

        // Variables de salida
               
        String cadenaFinal;          //Sobre la que haremos los cambios requeridos
        int numCaracteres;           //Longitud de la cadena
        char caracterCentral;        //Carácter central de la cadena
        String contieneM;            //SI o NO
        String terminaConsonante;    //SI o NO
        
        // Variables auxiliares
        
        int posCentral;   //la usaremos para calcular el carácter central
        char ultimaLetra; //la usaremos para almacenar la última letra
        
        // Clase Scanner para petición de datos de entrada
        
        Scanner teclado = new Scanner(System.in);

        //----------------------------------------------
        //                Entrada de datos 
        //----------------------------------------------
        
        //Se muestra la cabecera
        System.out.println("USO DE CADENA DE CARACTERES");
        System.out.println("---------------------------");
        
        //Se solicitan los datos que asignaremos a las variables
        System.out.print("Introduzca la letra del grupo al que pertenece: ");
        letraGrupo = teclado.next();
        
        //Mostramos la cadena original
        System.out.println("Cadena original: " + CADENA_ORIGINAL);

        //----------------------------------------------
        //                 Procesamiento 
        //----------------------------------------------
        
        //Primero eliminamos los espacios iniciales y finales usando substring()
        //También se podria haber usado CADENA_ORIGINAL.trim() 
        cadenaFinal = CADENA_ORIGINAL.substring(1, CADENA_ORIGINAL.length()-1);
        
        //Posteriormente eliminamos de la cadena 'Don Quijote'. Corregido según errata del foro        
        cadenaFinal = cadenaFinal.replace("Don Quijote", "");
        
        //Cambiamos la M por la L. 
        cadenaFinal = cadenaFinal.replace("M", "L");
        
        //Finalmente añadimos el grupo
        cadenaFinal = cadenaFinal + "-" + letraGrupo;
        
        //Calculamos la longitud del resultado final
        numCaracteres = cadenaFinal.length();
        
        //Almacenamos el caracter central
        //Para ello calculamos el índice
        posCentral = cadenaFinal.length() / 2;
        //Y seleccionamos el carácter que hay en dicha posición
        caracterCentral = cadenaFinal.charAt(posCentral);
        
        //Comprobamos si contiene la M usando el metodo contains()
        contieneM = cadenaFinal.contains("M") ? "SI" :" NO";
        
        //Comprobamos si la última letra es una consonante
        //Primero almacenamos la última letra en una variable
        ultimaLetra = cadenaFinal.charAt(cadenaFinal.length()-1);
        //Luego mediante una operacion condicional comprobamos las vocales, que son menos que las consonantes
        terminaConsonante = ultimaLetra == 'a' ||
                            ultimaLetra == 'A' ||
                            ultimaLetra == 'e' ||
                            ultimaLetra == 'E' ||
                            ultimaLetra == 'i' ||
                            ultimaLetra == 'I' ||
                            ultimaLetra == 'o' ||
                            ultimaLetra == 'O' ||
                            ultimaLetra == 'u' ||
                            ultimaLetra == 'U' 
                            ? "NO" : "SI";
        

        //----------------------------------------------
        //              Salida de resultados 
        //----------------------------------------------
        
        //Se muestra la cabecera
        System.out.println();
        System.out.println("RESULTADOS");
        System.out.println("----------");
        
        //Se muestran los resultados
        System.out.println("La cadena final es: " + cadenaFinal);
        System.out.println("La cadena final contiene: " + numCaracteres  + " caracteres");
        System.out.println("La cadena final contiene el caracter: " + caracterCentral  + " en su posición central");
        System.out.println("La cadena final contiene el caracter 'M': " + contieneM);
        System.out.println("La cadena final termina en consonante: " + terminaConsonante);

        
        
    }
}