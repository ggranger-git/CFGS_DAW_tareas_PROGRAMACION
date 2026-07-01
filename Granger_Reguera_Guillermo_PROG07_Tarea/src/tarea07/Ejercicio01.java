package tarea07;

import java.util.Set;
import java.util.HashSet;

/**
 * Ejercicio 1. Creando conjuntos de países.
 *
 * @author Guillermo Granger Reguera
 */
public class Ejercicio01 {

    public static void main(String[] args) {

        //----------------------------------------------
        //          Declaración de variables 
        //----------------------------------------------
        // Constantes
        final Set<String> PAISES_UE;
        final Set<String> PAISES_MUNDO;

        // Variables auxiliares
        // Declaramos arrays donde volcaremos los paises con el metodo de getARRAY correspondiente de la clase Utilidades
        String[] arrayUe, arrayMundo;

        // Variables de salida
        // Creamos nuevos HashSet para almacenar la union, interseccion y diferencia
        Set<String> union;
        Set<String> interseccion;
        Set<String> diferencia;
        
        //----------------------------------------------
        //                Entrada de datos 
        //----------------------------------------------
        // No hay entrada de datos, pues se usa un número fijo de elementos
        System.out.println("CONJUNTOS DE PAISES DE LA UE Y PAISES CON LAS MAYORES ECONOMÍAS MUNDIALES");
        System.out.println("-------------------------------------------------------------------------");

        //----------------------------------------------
        //                  Procesamiento
        //----------------------------------------------
        // Inicializamos los arrays que vamos a utilizar
        arrayUe = Utilidades.getARRAY_PAISES_UE();
        arrayMundo = Utilidades.getARRAY_PAISES_MUNDO();
        
        // Inicialimando las colecciones que vamos autilizar
        // Al usar conjuntos (Set) garantizamos que no se pueden repetir elementos
        PAISES_UE = new HashSet<>();
        PAISES_MUNDO = new HashSet<>();
        

        // Rellenamos los conjuntos de los paises de la UE.
        for (String ue : arrayUe){
            PAISES_UE.add(ue);
        }

        // Rellenamos los conjuntos de los paises con las mayores economías mundiales.
        for (String mundo : arrayMundo){
            PAISES_MUNDO.add(mundo);
        }

        union = new HashSet<>(PAISES_UE);
        interseccion = new HashSet<>(PAISES_UE);
        diferencia = new HashSet<>(PAISES_MUNDO);
        
        // Unión de los dos conjuntos
        union.addAll(PAISES_MUNDO);
        
        // Intersección de los conjuntos        
        interseccion.retainAll(PAISES_MUNDO);
        
        // Diferencia de los conjuntos
        diferencia.removeAll(PAISES_UE);
        
        //----------------------------------------------
        //              Salida de Resultados 
        //----------------------------------------------
        // Recorremos los conjuntos y mostramos su contenido por pantalla
        System.out.printf("Conjunto C1 (países UE):\n");

        Utilidades.mostrarPaises(PAISES_UE);

        System.out.printf("\nConjunto C2 (países mayores economías):\n");

        Utilidades.mostrarPaises(PAISES_MUNDO);

        System.out.printf("\nUnión C1 y C2:\n");
        Utilidades.mostrarPaises(union);

        System.out.printf("\nInterseccion C1 y C2:\n");
        Utilidades.mostrarPaises(interseccion);

        System.out.printf("\nDiferencia C1 y C2:\n");
        Utilidades.mostrarPaises(diferencia);
        
         /*
         * EXPLICACIÓN DEL EJERCICIO
         * -------------------------
         * 
         * Este programa trabaja con conjuntos (Set) de países para realizar
         * operaciones matemáticas entre ellos.
         * 
         * 1) Se definen dos conjuntos principales:
         *    - C1: Países pertenecientes a la Unión Europea.
         *    - C2: Países con las mayores economías mundiales.
         *
         * 2) Los datos se obtienen desde métodos auxiliares que devuelven arrays ya preparados
         *    de la clase Utilidades.
         *
         * 3) Esos arrays se recorren y sus elementos se añaden a estructuras
         *    tipo Set. Se utiliza Set porque:
         *       - No permite elementos duplicados.
         *       - Permite realizar operaciones matemáticas de conjuntos.
         *
         * 4) Antes de realizar las operaciones, se crean copias de los
         *    conjuntos originales. Esto es una buena práctica, ya que así
         *    evitamos modificar los conjuntos base.
         *
         * 5) Se realizan tres operaciones principales:
         *
         *    - Unión (C1 ∪ C2):
         *      Contiene todos los países que aparecen en cualquiera
         *      de los dos conjuntos, sin repetir ninguno.
         *
         *    - Intersección (C1 ∩ C2):
         *      Contiene únicamente los países que aparecen en ambos
         *      conjuntos al mismo tiempo.
         *
         *    - Diferencia (C2 − C1):
         *      Contiene los países con mayores economías que NO
         *      pertenecen a la Unión Europea.
         *
         * 6) Finalmente, se muestran por pantalla los conjuntos
         *    originales y los resultados de cada operación.
         */


    }
}
