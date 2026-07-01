package tarea07;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/** Ejercicio 2. Trabajando con listas de paises
 * @author Guillermo Granger Reguera
 */
public class Ejercicio02 {

    public static void main(String[] args) {
        
        //----------------------------------------------
        //          Declaración de variables 
        //----------------------------------------------
        
        // Constantes
        final List<String> PAISES_UE;
        final List<String> PAISES_MUNDO;
     
        // Variables auxiliares
        double pib;
        Iterator<String> it;
        String pais;
        
        // Declaramos arrays donde volcaremos los paises con el metodo de getARRAY correspondiente de la clase Utilidades
        String[] arrayUe, arrayMundo;
        // Declaramos HashSet para almacenar sin repetir paises que superan el billon de PIB
        Set<String> setSuperaBillon;
        // Declaramos ArrayList para almacenar paises que superan el billon de PIB
        List<String> listSuperaBillon;
        
        // Variables de salida


        
        //----------------------------------------------
        //               Entrada de datos 
        //----------------------------------------------
        
        // No hay entrada de datos, pues se usa un número fijo de elementos.
        
        System.out.println("LISTAS DE PAISES");
        System.out.println("----------------");

        // Inicializamos los arrays que vamos a utilizar
        arrayUe = Utilidades.getARRAY_PAISES_UE();
        arrayMundo = Utilidades.getARRAY_PAISES_MUNDO();
        

        // Instanciamos las colecciones para trabajar con ellas
        PAISES_UE = new ArrayList<>();
        PAISES_MUNDO = new ArrayList<>();
        
        // Rellenamos las listas de los paises correspondientes
        for (String ue : arrayUe){
            PAISES_UE.add(ue);
        }

        for (String mundo : arrayMundo){
            PAISES_MUNDO.add(mundo);
        }


        //----------------------------------------------
        //               Procesamiento
        //----------------------------------------------

        //Instanciamos las variables necesarias
        setSuperaBillon = new HashSet<>();
        listSuperaBillon = new ArrayList<>();
        
    

        System.out.println();
        System.out.printf("Contenido inicial de la lista países de la UE:  \n");
        Utilidades.mostrarPaises(PAISES_UE);
        
        System.out.println();   
        System.out.printf("Contenido inicial de la lista de países con mayores economías:  \n");
        Utilidades.mostrarPaises(PAISES_MUNDO);

  
        // Recorremos la lista de paises de la UE.
        
        // Inicializamos variable it de tipo iterator
        it = PAISES_UE.iterator();
        // Creamos un indice para almacenar el indice actual del arrayList ya que iterator no tiene set()
        int indice = 0;
        // Mientras haya datos se repite el bucle
        while (it.hasNext()) {
            // Se almacena el valor del String en la variable pais
            pais = it.next();
            // Con split tomamos la primera parte de la cadena y usamos el metodo envoltorio de la clase Double
            pib = Double.parseDouble(pais.split(" - ")[0]);
            // Si el valor es mayor que 1.0 la almacenamos en el HashSet y en el ArrayList correspondiente
            if (pib > 1.0) {
                setSuperaBillon.add(pais);
                listSuperaBillon.add(pais);
                // Se modifica la posicion del ArrayList anadiendo el caracter $$
                PAISES_UE.set(indice, "$$" + pais + "$$");
            }
            // Aumentamos el indice
            indice++;
        }




        // Ordenación de la lista por nombre del pais (alfabético) y la mostramos por pantalla
        System.out.println();  
        System.out.printf("Ordenación de la lista de países con mayores economías por nombre (alfabético):\n");
        Collections.sort(PAISES_MUNDO, new ComparadorPaisesPorNombre());
        Utilidades.mostrarPaises(PAISES_MUNDO);       
        
        // Ordenación de la lista de paises por PIB y la mostramos por pantalla
        System.out.println();  
        System.out.printf ("Ordenación de la lista de paises con mayores economías por PIB:\n");
        Collections.sort(PAISES_MUNDO, new ComparadorPaisesPorPIB());
        Utilidades.mostrarPaises(PAISES_MUNDO);    
        
        //----------------------------------------------
        //            Salida de resultados
        //----------------------------------------------
        
        System.out.println();     
        System.out.printf("Contenido final de la lista de Paises de la UE:\n");
        Utilidades.mostrarPaises(PAISES_UE);
        
        
        System.out.println();   
        System.out.printf("Contenido final de la lista de países de la UE con PIB superior a 1 Billón:\n");
        Utilidades.mostrarPaises(listSuperaBillon);
                
        System.out.println();   
        System.out.printf("Contenido final del conjunto de países de la UE con PIB superior a 1 Billón:\n");
        Utilidades.mostrarPaises(setSuperaBillon);
        

    }
}

        /**
         * Clase que permite comparar dos paises usando como criterio
         * de comparación su nombre. Se trata de una comparación alfabética.
         * @author Guillermo Granger Reguera
         */
        class ComparadorPaisesPorNombre implements Comparator<String>{
            @Override
            public int compare(String nombre1, String nombre2) { 
                // Troceamos con split y comparamos el segundo trozo que contiene el nombre
                String trozoNombre1 = nombre1.split(" - ")[1];
                String trozoNombre2 = nombre2.split(" - ")[1];

                return trozoNombre1.compareTo(trozoNombre2);
            }
        }


        /**
         * Clase que permite comparar dos paises usando como criterio
         * de comparación su PIB.
         * @author Guillermo Granger Reguera
         */
        class ComparadorPaisesPorPIB implements Comparator<String>{
            @Override
            public int compare(String pib1, String pib2) { 
                // Troceamos con split y comparamos el primer trozo que contiene el PIB
                double trozoPib1 = Double.parseDouble(pib1.split(" - ")[0]);
                double trozoPib2 = Double.parseDouble(pib2.split(" - ")[0]);

                return Double.compare(trozoPib1, trozoPib2);
            }
        }

        /*
         * EXPLICACIÓN DEL EJERCICIO
         * -------------------------
         *
         * Este programa trabaja con listas (List) de países que incluyen
         * información del PIB y el nombre en un mismo String con formato:
         *
         *      "PIB - NombrePais"
         *
         * El objetivo principal es:
         *  - Trabajar con listas (ArrayList).
         *  - Filtrar países según su PIB.
         *  - Modificar elementos de una lista.
         *  - Ordenar listas usando distintos criterios.
         *  - Comparar el uso de List y Set.
         *
         * ---------------------------------------------------------------
         * 1) CARGA DE DATOS
         * ---------------------------------------------------------------
         *
         * Los datos no se introducen por teclado. Se obtienen desde métodos
         * auxiliares que devuelven arrays con los países.
         *
         * Esos arrays se recorren y se almacenan en estructuras tipo
         * ArrayList para poder trabajar con ellas dinámicamente.
         *
         * ---------------------------------------------------------------
         * 2) FILTRADO DE PAÍSES SEGÚN PIB
         * ---------------------------------------------------------------
         *
         * Se recorre la lista de países de la UE utilizando un Iterator.
         *
         * Cada elemento tiene formato "PIB - Nombre".
         * Para obtener el PIB:
         *   - Se divide el texto usando split(" - ").
         *   - Se toma la primera parte (el PIB).
         *   - Se convierte a tipo double.
         *
         * Si el PIB es mayor que 1.0 (más de un billón):
         *   - Se añade el país a un HashSet.
         *   - Se añade también a un ArrayList.
         *   - Se modifica el elemento original en la lista de la UE,
         *     marcándolo con "$$" al principio y al final.
         *
         * El índice se controla manualmente porque Iterator no permite
         * modificar directamente elementos por posición.
         *
         * ---------------------------------------------------------------
         * 3) DIFERENCIA ENTRE LIST Y SET
         * ---------------------------------------------------------------
         *
         * - El ArrayList mantiene el orden de inserción y permite duplicados.
         * - El HashSet no permite elementos repetidos y no garantiza orden.
         *
         * Aquí se usan ambas estructuras para almacenar los países que
         * superan el billón de PIB y comparar su comportamiento.
         *
         * ---------------------------------------------------------------
         * 4) ORDENACIÓN DE LISTAS
         * ---------------------------------------------------------------
         *
         * La lista de países con mayores economías se ordena dos veces:
         *
         *  - Primero por nombre (orden alfabético).
         *    Para ello se usa un Comparator que:
         *       - Extrae el nombre con split.
         *       - Compara los nombres con compareTo().
         *
         *  - Después por PIB.
         *    Para ello se usa otro Comparator que:
         *       - Extrae el PIB.
         *       - Lo convierte a double.
         *       - Compara los valores numéricos.
         *
         * Esto demuestra cómo personalizar el criterio de ordenación
         * usando la interfaz Comparator.
         *
         * ---------------------------------------------------------------
         * 5) RESULTADOS FINALES
         * ---------------------------------------------------------------
         *
         * Finalmente se muestran:
         *
         *  - La lista de la UE modificada (con marcas en países > 1 billón).
         *  - La lista de países que superan el billón.
         *  - El conjunto de países que superan el billón.
         *
         * En resumen, el ejercicio trabaja:
         *
         *  - Uso de ArrayList y HashSet.
         *  - Recorrido con Iterator.
         *  - Manipulación de Strings con split().
         *  - Conversión de tipos (String → double).
         *  - Modificación de elementos en una lista.
         *  - Ordenación personalizada con Comparator.
         */
