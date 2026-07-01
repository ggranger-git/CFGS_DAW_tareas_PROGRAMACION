package tarea07;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;


/** Ejercicio 3. Mapa de Continentes y Países
 * @author Guillermo Granger Reguera
 */
public class Ejercicio03 {

    public static void main(String[] args) {
        
        //----------------------------------------------
        //    Declaración de variables y constantes
        //----------------------------------------------
        
        // Constantes
        final List<String> PAISES_MUNDO;

        // Variables auxiliares
        String[] arrayMundo;
        String nombrePais;
        String continente;
        double pib;
        String trozoPib;
        int inicioNombrePais;
        int finNombrePais;
        int inicioContinente;
        int finContinente;
        double pibAcumulado;
        
        // Variables de salida
        Map<String, List<String>> mapPaises;
        Map<String, Double> mapPib;


        //----------------------------------------------
        //               Entrada de datos 
        //----------------------------------------------
        
        // No se piden datos al usuario, ya que se usa un número fijo de elementos
        
        System.out.println("RELACIÓN DE PAISES y ACUMULADO DE PIB ORGANIZADOS POR CONTINENTES");
        System.out.println("-----------------------------------------------------------------");
        
        //----------------------------------------------
        //                  Procesamiento
        //----------------------------------------------
        
        // Instanciamos las variables con las que vamos a trabajar
        
        // TreeMao (para que se muestre ordenadamente) para almacenar Continente : Pais
        mapPaises = new TreeMap<>();
        // TreeMao (para que se muestre ordenadamente) para almacenar Continente : PIB
        mapPib = new TreeMap<>();
       
        // ArrayList donde almacenaremos el contenido del array PAISES_MUNDO
        // Se utiliza en esta ocasion la clase Arrays ya que en la plantilla del ejercicio 
        // al estar el import a dicha clase se sugiere su uso.
        arrayMundo = Utilidades.getARRAY_PAISES_MUNDO(); 
        PAISES_MUNDO = Arrays.asList(arrayMundo);

        // Recorremos la lista de países y creamos el mapa continentes => países del continente.       
        
        for (String pais : PAISES_MUNDO){
            
               // Primero se trocea la informacion de una manera diferente al ejercicio 1 ya que no nos vale el split
               
               // Se extrae el PIB
               trozoPib = pais.substring(0, pais.indexOf(" - ")); 
               pib = Double.parseDouble(trozoPib);
               
               // Se extrae el nombre del pais sabiendo el inicio y el final
               inicioNombrePais = pais.indexOf(" - ") + 3; 
               finNombrePais = pais.indexOf(" (");
               nombrePais = pais.substring(inicioNombrePais, finNombrePais);
               
               // Y por ultimo el continente al que pertenece
               inicioContinente = pais.indexOf("(") + 1; 
               finContinente = pais.indexOf(")"); 
               continente = pais.substring(inicioContinente, finContinente);
               
               // Primero se compueba si existe o no la clave en el TreeMap. Si no existe se añade
               if (!mapPaises.containsKey(continente)) { 
                   mapPaises.put(continente, new ArrayList<>()); 
               } 
               // Y luego se añade el valor asociando continente : pais
               mapPaises.get(continente).add(nombrePais);
               
               
               // Primero se compueba si existe o no la clave en el TreeMap. Si no existe se añade
               if (!mapPib.containsKey(continente)) { 
                   mapPib.put(continente, 0.0); 
               } 
               
               // Se calcula el PIB acumulado en esa clave
               pibAcumulado = mapPib.get(continente);
               // Y luego se le suma el PIB del pais actual al PIB acumulado
               mapPib.put(continente, pibAcumulado + pib);
               
               
        }
        
        
        //----------------------------------------------
        //           Salida de resultados
        //----------------------------------------------
        
        // Se recore con un bucle for each el TreeMap que contiene el par continente : lista de paises
        System.out.printf("Contenido del mapa de países organizados por continentes:\n\n");
        for (String resultadoPais : mapPaises.keySet()) { 
            System.out.printf("Países de %s: %s\n", resultadoPais , mapPaises.get(resultadoPais));
        }
        
        
        // Se recore con un bucle for each el TreeMap que contiene el par continente : pib total
        System.out.printf("\nContenido del mapa de PIB total por continente:\n\n");
        for (String resultadoPib : mapPib.keySet()) { 
            System.out.printf("Continente: %s ---> PIB Total: %.2f\n",resultadoPib, mapPib.get(resultadoPib));
        }
        
        /*
        * EXPLICACIÓN DEL EJERCICIO
        * -------------------------
        *
        * Este programa trabaja con mapas (Map) para organizar información
        * de países según su continente y calcular el PIB acumulado por cada uno.
        *
        * Cada país tiene un formato de texto similar a:
        *
        *      "PIB - NombrePais (Continente)"
        *
        * El objetivo del ejercicio es:
        *  - Separar correctamente cada parte del texto.
        *  - Agrupar países por continente.
        *  - Calcular el PIB total de cada continente.
        *  - Mostrar los resultados ordenados.
        *
        * ---------------------------------------------------------------
        * 1) CARGA DE DATOS
        * ---------------------------------------------------------------
        *
        * No se introducen datos por teclado.
        * Se obtiene un array con los países desde un método auxiliar.
        * Ese array se convierte en una lista para poder recorrerlo fácilmente.
        *
        * ---------------------------------------------------------------
        * 2) ESTRUCTURAS UTILIZADAS
        * ---------------------------------------------------------------
        *
        * Se utilizan dos TreeMap:
        *
        *  - mapPaises:
        *      Clave   → Continente
        *      Valor   → Lista de países pertenecientes a ese continente
        *
        *  - mapPib:
        *      Clave   → Continente
        *      Valor   → PIB total acumulado de ese continente
        *
        * Se usa TreeMap en lugar de HashMap porque mantiene las claves
        * ordenadas alfabéticamente.
        *
        * ---------------------------------------------------------------
        * 3) PROCESAMIENTO DE CADA PAÍS
        * ---------------------------------------------------------------
        *
        * Se recorre la lista de países y, para cada uno:
        *
        * 1. Se extrae el PIB:
        *    - Se toma el texto desde el inicio hasta " - ".
        *    - Se convierte a tipo double.
        *
        * 2. Se extrae el nombre del país:
        *    - Se localiza el inicio después de " - ".
        *    - Se toma hasta antes del paréntesis.
        *
        * 3. Se extrae el continente:
        *    - Se toma el texto entre "(" y ")".
        *
        * ---------------------------------------------------------------
        * 4) CONSTRUCCIÓN DEL MAPA DE PAÍSES
        * ---------------------------------------------------------------
        *
        * Para cada continente:
        *
        *  - Si no existe como clave en el mapa, se crea una nueva entrada
        *    con una lista vacía.
        *
        *  - Se añade el nombre del país a la lista asociada
        *    a ese continente.
        *
        * Así se construye la relación:
        *
        *      Continente → [lista de países]
        *
        * ---------------------------------------------------------------
        * 5) CÁLCULO DEL PIB ACUMULADO
        * ---------------------------------------------------------------
        *
        * Para cada continente:
        *
        *  - Si no existe en el mapa de PIB, se inicializa con 0.0.
        *
        *  - Se obtiene el PIB acumulado actual.
        *  - Se le suma el PIB del país que se está procesando.
        *  - Se actualiza el valor en el mapa.
        *
        * Así se construye la relación:
        *
        *      Continente → PIB total acumulado
        *
        * ---------------------------------------------------------------
        * 6) MOSTRAR RESULTADOS
        * ---------------------------------------------------------------
        *
        * Finalmente se recorren ambos mapas:
        *
        *  - Primero se muestra el listado de países organizados
        *    por continentes.
        *
        *  - Después se muestra el PIB total acumulado
        *    de cada continente.
        */

 
    }
}