package ejercicio1;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Ejercicio 1: Trabajo con diferentes tipos de archivos:
 *     a) Archivos de texto: Lectura y escritura
 *     b) Archivos binarios (serialización): Lectura y escritura.
 *
 * @author Granger Reguera Guillermo
 */
public class Ejercicio1 {


    public static void main(String args[]) throws IOException {

        //----------------------------------------------
        //          Declaracion de variables 
        //----------------------------------------------
        // Variables de entrada
        
        // Variable para almacenar la ruta del fichero ListadoProfesores.txt
        String rutaProfesores = System.getProperty("user.dir") + "/recursos/ListadoProfesores.txt";
        // Variable tipo File con la correspondiente ruta
        File fProfesores = new File(rutaProfesores);
        
        // Variables de salida
        
        // Variable para almacenar la ruta del fichero instituto.txt
        String rutaInstitutoTexto = System.getProperty("user.dir") + "/recursos/Instituto.txt";
        // Variable tipo File con la correspondiente ruta
        File fInstituto = new File(rutaInstitutoTexto);
        
        // Variable para almacenar la ruta del fichero instituto.dat
        String rutaInstitutoBinario = System.getProperty("user.dir") + "/recursos/Instituto.dat";
        // Variable tipo File con la correspondiente ruta
        File fInstitutoBinario = new File(rutaInstitutoBinario);
        
        
        // Variables auxiliares
        String linea, nombre, especialidad, departamento;
        LocalDate fechaIncorporacion;
        String[] lineaTroceada, modulos, profesores, profeTroceado;
        

        // Variables tipo Instituto para volcar los datos y para recuperarlos del archivo binario
        Instituto instituto, institutoLectura;
        
                
        
        //*******************************************************************
        //  PARTE 1: Lectura/Escritura de Profesores en ficheros de texto
        //*******************************************************************
        
        // Se inicializa el objeto Instituto donde guardaremos la lista de Profesores
        instituto = new Instituto();
        
        //------------------------------------------------------------------
        //       Lectura del archivo de texto ListadoProfesores.txt
        //------------------------------------------------------------------
        
        // Abrimos el archivo de profesores para la lectura.
         System.out.println("Abriendo archivo de profesores...");

        // Se usa un "try-with-resources" que facilita cerrar recursos que se utilizan en un bloque try-catch
        try (
            // Se crea un objeto tipo BufferedReader para la lectura de ListadoProfesores.txt
            BufferedReader br = new BufferedReader(new FileReader(fProfesores));){
            
            // Mientras la nueva linea contenga datos (no sea null)
            while ((linea = br.readLine()) != null){
                
                // Se procede a trocear cada linea para obtener los diferentes atributos
                lineaTroceada = linea.split(";");
                nombre = lineaTroceada[0];
                especialidad = lineaTroceada[1];
                fechaIncorporacion = LocalDate.parse(lineaTroceada[2]);
                departamento = lineaTroceada[3];
                
                // Ademas se trocea la parte que contiene los modulos para almacenarlos en un ArrayList
                modulos = lineaTroceada[4].split(",");
                // Se declara el ArrayList
                ArrayList<String> listaModulos = new ArrayList<>();
                // Añadimos todo el contenido del array con todos los trozos en el ArrayList
                Collections.addAll(listaModulos, modulos);
                
                // Finalmente se crea un objeto profesor con todos los datos obtenidos
                Profesor p = new Profesor(nombre, especialidad, fechaIncorporacion, listaModulos, departamento);
                // Y se añade el profesor al objeto tipo Instituto
                instituto.add(p);
                
            }
        // Se controlan las posibles excepciones  
        // Que el archivo de datos no se encuentre en la ruta especificada
        } catch (FileNotFoundException e) {
            System.out.println("Error, archivo no encontrado ¡¡");
        // Que ocurra un error inesperado durante la transferencia de datos
        } catch (IOException e) {
            System.out.println("Error de entrada/salida");
        }
        
        // Se muestra mensaje de cierre 
        System.out.println("Cerrando archivo de profesores...");
        System.out.println();


        //-------------------------------------------------------
        //      Escritura del archivo de texto Instituto.txt
        //-------------------------------------------------------
        
        // Abrimos el archivo de salida para almacenar la información de los profesores.
        System.out.println("Abriendo archivo del instituto...");
        
        // Se muestra contenido del objeto instituto con el metodo toString
        System.out.println(instituto.toString());

        
        // Se usa un "try-with-resources" que facilita cerrar recursos que se utilizan en un bloque try-catch
        try (
            // Se crea un objeto tipo PrintWriter para la escritura de Instituto.txt
            PrintWriter pwInstituto = new PrintWriter(new FileWriter(fInstituto));){
            
            // Se escribe la cabecera una sola vez al principio     
            pwInstituto.println("");
            pwInstituto.println("*****************************************************************************");
            pwInstituto.println("LISTADO DE PROFESORES");
            pwInstituto.println("*****************************************************************************");
            
            // Obtenemos un array con cada linea obtenida del metodo toString del obteto Instituto con split
            profesores = instituto.toString().split("\n");
            // Troceamos cada linea obtenida con split y procedemos a la escritura en Instituto.txt
            for (String lineaProfe : profesores){
                profeTroceado = lineaProfe.split(";");
                // Usamos substring para eliminar el primer caracter de cada linea #
                pwInstituto.printf("NOMBRE DEL PROFESOR: %s",profeTroceado[0].substring(1));
                pwInstituto.printf("\nESPECIALIDAD: %s",profeTroceado[1]);
                pwInstituto.printf("\nFECHA DE INSCRIPCION: %s",profeTroceado[2]);
                pwInstituto.printf("\nDEPARTAMENTO: %s",profeTroceado[3]);
                pwInstituto.printf("\nMODULOS: %s",profeTroceado[4]);
                pwInstituto.println("");
                pwInstituto.println("*****************************************************************************");
            }
              
        // Se controlan las posibles excepciones  
        // Que el archivo de datos no se encuentre en la ruta especificada
        } catch (FileNotFoundException e) {
            System.out.println("Error, archivo no encontrado ¡¡");
        // Que ocurra un error inesperado durante la transferencia de datos
        } catch (IOException e) {
            System.out.println("Error de entrada/salida");
        }
           
        // Se muestra mensaje de cierre 
        System.out.println("Cerrando archivo del Instituto...");
            
        System.out.println();
        System.out.println("Archivos de texto cerrados y procesamiento finalizado");
        System.out.println("-----------------------------------------------------");
        System.out.println();
        
        
        //***********************************************************************
        //  PARTE 2: Persistencia de Objetos mediante Serialización en Java
        //***********************************************************************
        
        //--------------------------------------------------------
        // Escritura del archivo serializable Instituto.dat
        //--------------------------------------------------------
        
        // Se implementa la interfaz Serializable en las clases Instituto y Profesor
        
        // Se usa un "try-with-resources" que facilita cerrar recursos que se utilizan en un bloque try-catch
        try (
            // Se crea un objeto tipo ObjectOutputStream para la escritura de Instituto.dat
            ObjectOutputStream ossInstituto = new ObjectOutputStream(new FileOutputStream(fInstitutoBinario));){
            // Escribimos en el archivo
            ossInstituto.writeObject(instituto);
            // Mostramos mensaje de confirmacion
            System.out.println("Archivo serializable 'Instituto.dat' generado correctamente.\n");
        
        // Se controlan las posibles excepciones  
        // Que el archivo de datos no se encuentre en la ruta especificada
        } catch (FileNotFoundException e) {
            System.out.println("Error, archivo no encontrado ¡¡");
        // Que ocurra un error inesperado durante la transferencia de datos
        } catch (IOException e) {
            System.out.println("Error de entrada/salida");
        }
        
        
        
        //--------------------------------------------------------
        // Lectura del archivo serializable Instituto.dat
        //--------------------------------------------------------  
        
        // Se usa un "try-with-resources" que facilita cerrar recursos que se utilizan en un bloque try-catch
        try (
            // Se crea un objeto tipo ObjectInputStream para la lectura de Instituto.dat
            ObjectInputStream oisInstituto = new ObjectInputStream(new FileInputStream(fInstitutoBinario));){
            // Volvamos el contenido del archivo en un objeto tipo Instituto haciendo un casting ya que nos devuelve un tipo generico Objetc
            institutoLectura = (Instituto)oisInstituto.readObject();
            // Mostramos mensaje de confirmacion
            System.out.println("Archivo serializable leido correctamente.\n");
            
            //----------------------------------------------
            // Mostrar datos leídos de Instituto.dat 
            //----------------------------------------------
            
            System.out.println("Contenido del Instituto leido desde archivo serializable:\n");
            System.out.println(institutoLectura.toString());
            
        // Se controlan las posibles excepciones
        // Que el archivo de datos no se encuentre en la ruta especificada
        } catch (FileNotFoundException e) {
            System.out.println("Error, archivo no encontrado ¡¡");
        // Que ocurra un error inesperado durante la transferencia de datos
        } catch (IOException e) {
            System.out.println("Error de entrada/salida");
        // Que el sistema no reconozca el tipo de objeto que se está intentando importar    
        } catch (ClassNotFoundException e) {
            System.out.println("Error, nsose pudo acceder a la clase adecuada para revertir la Serialización al leer del fichero.");
        }
        
        // Mostramos mensaje de confirmacion
        System.out.println("\nArchivos serializados cerrados y procesamiento finalizado.\n");
        System.out.println("Fin del programa.");
    }
}

/***********************************************************************************************
************************************   MEGA RESUMEN / CHULETA   ********************************
***********************************************************************************************

OBJETIVO DEL PROGRAMA
---------------------
Este programa demuestra el trabajo con diferentes tipos de archivos en Java:

1) Archivos de TEXTO
   - Lectura desde un archivo .txt
   - Escritura en otro archivo .txt

2) Archivos BINARIOS mediante SERIALIZACIÓN
   - Guardar objetos en un archivo .dat
   - Recuperar esos objetos desde el archivo

El programa procesa información de profesores, los almacena en un objeto Instituto
y posteriormente guarda esa información tanto en un archivo de texto como en un
archivo binario serializado.


=================================================================================
FASE 0: DECLARACIÓN Y PREPARACIÓN DE VARIABLES
=================================================================================

Se declaran tres tipos de variables principales:

1) VARIABLES DE RUTA Y ARCHIVOS
--------------------------------

Se construyen rutas de archivos usando:

    System.getProperty("user.dir")

Esto obtiene el directorio actual del proyecto. Luego se concatena con la carpeta
/recursos para acceder a los archivos.

Se crean tres rutas:

- ListadoProfesores.txt  ? archivo de entrada
- Instituto.txt          ? archivo de salida de texto
- Instituto.dat          ? archivo de salida binario

Posteriormente se crean objetos File asociados a cada ruta.

La clase File representa archivos o directorios en el sistema.


2) VARIABLES AUXILIARES
------------------------

Se utilizan para procesar la información que se lee del archivo:

String linea
    Guarda cada línea leída del archivo.

String nombre
String especialidad
LocalDate fechaIncorporacion
String departamento

    Variables que almacenan los campos de cada profesor.

String[] lineaTroceada
    Array para dividir cada línea del archivo usando split(";").

String[] modulos
    Array para dividir los módulos usando split(",")

String[] profesores
String[] profeTroceado

    Se usan posteriormente para dividir el contenido generado por toString().


3) OBJETOS DE LA APLICACIÓN

Instituto instituto
    Contenedor principal donde se guardarán todos los profesores.

Instituto institutoLectura
    Objeto que se utilizará para recuperar los datos desde el archivo binario.


=================================================================================
PARTE 1: TRABAJO CON ARCHIVOS DE TEXTO
=================================================================================

Esta parte tiene dos fases:

1) Leer un archivo de texto
2) Generar un nuevo archivo de texto con formato


---------------------------------------------------------
1. LECTURA DEL ARCHIVO ListadoProfesores.txt
---------------------------------------------------------

Se abre el archivo usando:

BufferedReader + FileReader

BufferedReader permite leer texto línea por línea.

Se utiliza la estructura:

try-with-resources

Esto es importante porque:
- abre el recurso automáticamente
- lo cierra automáticamente al terminar
- evita fugas de recursos


El bucle principal es:

while ((linea = br.readLine()) != null)

Esto significa:

- Leer una línea
- Si no es null (fin de archivo)
- procesarla


Cada línea del archivo tiene este formato:

nombre;especialidad;fecha;departamento;modulo1,modulo2,modulo3


Ejemplo:

Juan Perez;Informatica;2015-09-01;Tecnologia;Programacion,BaseDatos,Sistemas


Proceso de transformación:

1) Dividir la línea por ";"

linea.split(";")

Esto genera un array con cada campo.


2) Asignar los valores a variables

nombre
especialidad
fecha
departamento


3) Convertir la fecha

LocalDate.parse()

Transforma un String tipo:

2015-09-01

en un objeto LocalDate.


4) Procesar los módulos

Los módulos vienen separados por comas.

Se usa:

split(",")

para convertirlos en un array.


5) Convertir el array en ArrayList

Se crea:

ArrayList<String> listaModulos

y se utiliza:

Collections.addAll()

para copiar todos los módulos dentro del ArrayList.


6) Crear el objeto Profesor

Con todos los datos obtenidos se instancia:

new Profesor(...)


7) Guardar el profesor en el Instituto

Se usa el método:

instituto.add(p)

Esto significa que el objeto Instituto actúa como una colección de profesores.


Al terminar el bucle:
- todos los profesores del archivo están cargados en memoria.


---------------------------------------------------------
2. ESCRITURA DEL ARCHIVO Instituto.txt
---------------------------------------------------------

Ahora se genera un nuevo archivo de texto con formato más legible.

Se usa:

PrintWriter + FileWriter

PrintWriter permite escribir texto fácilmente.


Primero se escribe una cabecera:

*************************************************************************
LISTADO DE PROFESORES
*************************************************************************


Después se obtiene el contenido del Instituto mediante:

instituto.toString()


Este método devuelve todos los profesores como texto.


El resultado se divide en líneas usando:

split("\n")

para procesar cada profesor individualmente.


Cada línea se vuelve a dividir usando:

split(";")

porque el método toString usa ";" como separador.


Se obtiene entonces:

nombre
especialidad
fecha
departamento
modulos


Se usa:

substring(1)

para eliminar el carácter "#" que aparece al inicio del nombre.


Finalmente se escribe la información con formato usando:

printf()

Esto permite generar un archivo estructurado y fácil de leer.


Ejemplo de salida:

NOMBRE DEL PROFESOR: Juan Perez
ESPECIALIDAD: Informatica
FECHA DE INSCRIPCION: 2015-09-01
DEPARTAMENTO: Tecnologia
MODULOS: Programacion,BaseDatos,Sistemas

*************************************************************************


=================================================================================
PARTE 2: SERIALIZACIÓN DE OBJETOS
=================================================================================

La serialización permite:

GUARDAR OBJETOS COMPLETOS en archivos binarios.


Para que funcione:

las clases deben implementar:

Serializable


En este caso:

Profesor implements Serializable
Instituto implements Serializable


---------------------------------------------------------
1. ESCRITURA DEL ARCHIVO BINARIO
---------------------------------------------------------

Se utiliza:

ObjectOutputStream + FileOutputStream


FileOutputStream
    abre el archivo binario.

ObjectOutputStream
    convierte objetos en secuencias de bytes.


La escritura se hace con:

writeObject(instituto)


Esto guarda TODO el objeto Instituto, incluyendo:

- todos los profesores
- sus módulos
- todas las estructuras internas


El resultado es un archivo:

Instituto.dat


---------------------------------------------------------
2. LECTURA DEL ARCHIVO BINARIO
---------------------------------------------------------

Para recuperar el objeto se utiliza:

ObjectInputStream + FileInputStream


Se usa:

readObject()

pero este método devuelve un tipo genérico:

Object


Por eso es necesario hacer:

casting

(Instituto)


Entonces se obtiene nuevamente un objeto Instituto completo.


Es decir:

el objeto vuelve a existir en memoria exactamente igual
a como estaba antes de guardarlo.


Finalmente se muestra su contenido con:

toString()


=================================================================================
CONTROL DE EXCEPCIONES
=================================================================================

Durante el programa se controlan varias excepciones:

FileNotFoundException
    El archivo no existe o la ruta es incorrecta.

IOException
    Error general de entrada/salida.

ClassNotFoundException
    Puede ocurrir al deserializar si la clase no existe
    o no coincide con la versión usada al serializar.


=================================================================================
RESUMEN GENERAL DEL FLUJO DEL PROGRAMA
=================================================================================

1) Crear objeto Instituto vacío

2) Leer archivo ListadoProfesores.txt

3) Convertir cada línea en objeto Profesor

4) Guardar todos los profesores dentro de Instituto

5) Mostrar el contenido del Instituto

6) Generar archivo de texto Instituto.txt con formato

7) Serializar el objeto Instituto en Instituto.dat

8) Leer nuevamente el archivo binario

9) Reconstruir el objeto Instituto desde el archivo

10) Mostrar el contenido recuperado


=================================================================================
CONCEPTOS CLAVE QUE DEMUESTRA ESTE PROGRAMA
=================================================================================

? Lectura de archivos de texto
? Escritura de archivos de texto
? Uso de BufferedReader
? Uso de PrintWriter
? Uso de FileReader y FileWriter
? Uso de split() para procesar texto
? Conversión de String a LocalDate
? Uso de ArrayList
? Uso de Collections.addAll()
? Serialización de objetos
? ObjectOutputStream
? ObjectInputStream
? Casting de objetos
? Manejo de excepciones
? Uso de try-with-resources
? Persistencia de objetos

***********************************************************************************************
*************************************** FIN DEL RESUMEN ***************************************
***********************************************************************************************
*/
