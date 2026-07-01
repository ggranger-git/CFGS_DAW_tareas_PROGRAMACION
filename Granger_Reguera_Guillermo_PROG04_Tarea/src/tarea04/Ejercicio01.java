package tarea04;

import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * @author Guillermo Granger Reguera
 *
 * En este programa se ha utilizado parte de lo visto en la unidad 4.
 * Se ha trabajado con una matriz bidimensional la cual hemos recorrido con estructuras repetitivas (FOR)
 * Se han empleado expresiones regulares para controlar el formato de entrada de ciertos valores
 * Se han mostrado por pantalla textos con salida formateada usando PRINTF
 *
 */


public class Ejercicio01 {

    public static void main(String[] args) {

        //----------------------------------------------
        //          Declaración de variables 
        //----------------------------------------------
        // Constantes   
        final int COLUMNAS_INVENTARIO = 5;  //Número de columnnas que almacenaremos en el inventario.

        // Variables de entrada
        int cantidadDispositivos;  //Almacena cantidad de dispositivos. Será las filas de nuestra matriz
        String codigo, nombre, tipo, estado, precio; //Almacena los datos de las 5 columnas de la matriz
        int opcionMenu; //Para almacenar entrada por teclado cuando se presenta el menu
        String codigoBuscar; //Para almacenar entrada por teclado del codigo a buscar

        // Variables auxiliares
        boolean existeCodigo; //Para controlar si el código ya existe o no
        boolean encontrada = false;   //Para controlar si hay coincidencias en la búsqueda
        String regexCodigo = "DISP-[0-9]{4}"; //Expresión regular para controlar el formato del código
        String regexTipo = "[ORMIormi]";      //Expresión regular para controlar el tipo
        String regexEstado = "[DRVdrv]";      //Expresión regular para controlar el estado
        String regexPrecio = "[1-9][0-9]*(\\.[0-9]{1,2})?";   //Expresión regular para controlar el precio con uno o dos decimales opcionales

        // Clase Scanner para petición de datos de entrada  
        Scanner teclado = new Scanner(System.in);

        //----------------------------------------------
        //                Entrada de datos 
        //----------------------------------------------  
        System.out.println("Ejercicio 1: Inventario de dispositivos\n");
        System.out.println("---------------------------------------\n");

        //Solicitamos cuántos dispositivos se desea registrar, hasta que se indique un número positivo 
        do {
            System.out.print("¿Cuantos dispositivos desea registrar?: ");
            cantidadDispositivos = teclado.nextInt();
            teclado.nextLine(); //Limpiamos el buffer
            //Mostramos un mensaje indicando que el número debe ser positivo
            if (cantidadDispositivos <= 0) {
                System.out.println("Introduzca un valor positivo");
            }
        } while (cantidadDispositivos <= 0);

        //----------------------------------------------
        //                 Procesamiento 
        //----------------------------------------------
        //Creamos la matriz de cantidadDispositivos (filas) x COLUMNAS_INVENTARIO (columnas)
        String[][] matriz = new String[cantidadDispositivos][COLUMNAS_INVENTARIO];

        //----------------------------------------------
        //                Entrada de datos 
        //---------------------------------------------- 
        //Para cada dispositivo, pedimos Código, Nombre, Tipo, Estado y Precio
        for (int i = 0; i < cantidadDispositivos; i++) {
            //Cabecera de cada dispositivo
            System.out.println("\n--- Dispositivo " + (i + 1) + " ---\n");

            //Solicitud del código hasta que cumpla la regla y no este repetido
                   
            do {
                existeCodigo=false;
                System.out.print("Introduzca Código (DISP-XXXX): ");
                codigo = teclado.nextLine();
                for (int j = 0; j <= i; j++) {
                    if (codigo.equals(matriz[j][0])) {
                        existeCodigo = true;
                        System.out.println("¡¡¡ El código " + codigo + " ya existe !!! info: (en la posición " + j + " de la matriz)");
                    }
                }
            //Se repite mientras se cumpla una de las dos condiciones (que exista o su formato sea incorrecto)    
            } while (existeCodigo || !codigo.matches(regexCodigo));

            //Solicitud del nombre una sola vez
            System.out.print("Introduzca el nombre del dispositivo: ");
            nombre = teclado.nextLine();

            //Solicitud del tipo hasta que sea O, R, M o I
            do {
                System.out.print("Tipo O->Ordenador / R->Router / M->Monitor / I->Impresora: ");
                tipo = teclado.nextLine();
            } while (!tipo.matches(regexTipo));

            //Solicitud del estado hasta que sea D, R o V
            do {
                System.out.print("Estado D->Disponible / R->Reparación / V->Vendido: ");
                estado = teclado.nextLine();
            } while (!estado.matches(regexEstado));

            //Solicitud del precio hasta que sea un número válido con uno o dos decimales separados por .
            //Se podria haber pedido un Double por teclado y convertirlo con String.format()
            do {
                System.out.print("Precio: ");
                precio = teclado.nextLine();
                if (!precio.matches(regexPrecio)) {
                    System.out.println("Error: debe introducir un número válido (uno o dos decimales usando .)");
                }
            } while (!precio.matches(regexPrecio));

            //Asignación de valores a la matriz. Por cada fila asignamos manualmente sus respectivas columnas.
            matriz[i][0] = codigo;
            matriz[i][1] = nombre;
            matriz[i][2] = tipo;
            matriz[i][3] = estado;
            matriz[i][4] = precio;
        }

        //Una ve que tenemos la matriz creada, mostramos el menú de opciones
        //Usamos un do while para mostrarlo al menos una vez hasta que se introduzca la opción 3 - condición de salida
        try {
            do {
                System.out.println("\n\nMenú de opciones");
                System.out.println("1. Mostrar el inventario completo");
                System.out.println("2. Buscar dispositivos por código");
                System.out.println("3. Salir");

                System.out.print("\nSeleccione una opción: ");
                opcionMenu = teclado.nextInt(); //Si se introduce un valor no numérico dara error con un try catch
                teclado.nextLine(); //Limpiamos el buffer

                //Usamos un switch para realizar una acción u otra segun la opción introducida 
                //Dicha opción se almacena en una variable cuyo valor leeremos por teclado con Scanner
                switch (opcionMenu) {

                    case 1:
                        //----------------------------------------------
                        //              Salida de resultados 
                        //----------------------------------------------

                        //Se muestra cabecera formateada con printf indicando tipo y longitud para que todo quede alineado
                        System.out.println("\n--- INVENTARIO COMPLETO ---\n");
                        System.out.printf("%-10s | %-20s | %-4s | %-6s | %-7s",
                                "CODIGO", "NOMBRE", "TIPO", "ESTADO", "PRECIO");
                        System.out.println("\n------------------------------------------------------------");

                        //Recorremos cada fila de la matriz y mostramos de manera formateada cada columna
                        //Todos se muestran como texto salvo el precio que se muestra como flotante con un decimal y signo €
                        //Controlamos los margenes de la matriz (filas) con la variable cantidadDispositivos
                        for (int fila = 0; fila < cantidadDispositivos; fila++) {
                            System.out.printf("%-10s | %-20s | %-4s | %-6s | %6.1f € \n",
                                         matriz[fila][0],                  //Se muestra el código tal cual ya que se validó el formato en la entrada
                                    matriz[fila][1].toUpperCase(),    //Se muestra en mayúsculas 
                                    matriz[fila][2].toUpperCase(),    //Se muestra en mayúsculas 
                                    matriz[fila][3].toUpperCase(),    //Se muestra en mayúsculas
                                    Double.valueOf(matriz[fila][4])); //Se convierte el String a tipo flotante con un decimal 
                        }
                        break; //Salida tras la ejecución

                    case 2:

                        //Usamos un do while para solicitar código hasta que sea correcto según la expresión regular
                        do {
                            System.out.print("Introduzca el código del dispositivo para buscar su precio (DISP-XXXX): ");
                            codigoBuscar = teclado.nextLine();
                        } while (!codigoBuscar.matches(regexCodigo));

                        //Recorremos cada fila 
                        for (int b = 0; b < cantidadDispositivos; b++) {
                            //Y comprobamos coincidencia de su columna con índice 0 (donde se almacena el código)
                            if (codigoBuscar.equals(matriz[b][0])) {
                                //Si lo encuentra imprimimos el precio con formato.
                                System.out.printf("PRECIO: %6.1f €", Double.valueOf(matriz[b][4]));
                                encontrada = true; //Indicamos en esta variable bandera que tenemos una coincidencia
                            }
                        }
                        if (!encontrada) {
                            //En caso de no  haber coincidencias se imprime un mensaje indicándolo
                            System.out.println("Código no encontrado.");
                        }

                        break; //Salida tras la ejecución

                    case 3:

                        //Se muestra mensaje de salida 
                        System.out.println("Saliendo del programa ..........");
                        break; //Salida tras la ejecución

                    default:
                        //En caso de otro valor se muestra mensaje de error
                        System.out.println("Opción no válida, por favor elige una opción correcta.");
                }

            } while (opcionMenu != 3); //Condición de salida del while
        } catch (InputMismatchException e) {
            System.out.println("Ha introducido un valor no numerico");
        }
    teclado.close(); //Cerramos la entrada por teclado 
    }
}
