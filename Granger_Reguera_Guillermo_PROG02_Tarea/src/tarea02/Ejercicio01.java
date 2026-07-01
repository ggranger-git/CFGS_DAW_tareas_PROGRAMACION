package tarea02;

import java.util.Scanner;

/**
 * Ejercicio 1. Gestión de un Gimnasio.
 *
 * @author Guillermo Granger Reguera
 */
public class Ejercicio01 {

    public static void main(String[] args) {

        //----------------------------------------------
        //          Declaración de variables 
        //----------------------------------------------
        // Constantes
        final double FITNESS = 10.0;
        final double YOGA = 15.0;
        final double MUSC = 20.0;

        // Variables de entrada
        int opcionMenu; //almacena la opcion elegida y sera usada por el switch-case
        int ivaTipo1;
        int ivaTipo2;
        int ivaTipo3;
        int tipoMatricula;
        int descuento;
        int totalFitness, totalYoga, totalMusc = 0;
        

        // Variables de salida
        double pvpFitness;
        double pvpYoga;
        double pvpMusc;
        double pvpOferta = 0;

        //Variables auxiliares
        double totalMatriculas = 0; //la usaremos como acumulador
        
        
        // Clase Scanner para petición de datos de entrada
        Scanner teclado = new Scanner(System.in);

        //Este texto se mostrara una sola vez al ejecutar el programa
        System.out.println("EJERCICIO 1: GESTIÓN DE UN GIMNASIO");
        System.out.println("-----------------------------------");
        System.out.println("TIPOS DE MATRICULAS: 1. FITNESS - 2. YOGA - 3. MUSCULACIÓN");
        System.out.println("Precio de la matrícula tipo 1 (FITNESS): 10.0€");
        System.out.println("Precio de la matrícula tipo 2 (YOGA): 15.0€");
        System.out.println("Precio de la matrícula tipo 3 (MUSCULACIÓN): 20.0€");
        System.out.println("");

        //----------------------------------------------
        //                Entrada de datos 
        //----------------------------------------------
        //Mediante un DO WHILE nos aseguramos de que al menos el menú se muestra una vez
        //La condición se salida sera que elijamos 4
        //Si la opción es otra se solicitara una nueva opción
        //Si la opción no es 1, 2, 3 o 4 daremos error mediante default
        do {
            System.out.println("");
            System.out.println("--- MENÚ DE OPERACIONES ---");
            System.out.println("1. Calcular PVP de cada matrícula.");
            System.out.println("2. Aplicar oferta a un tipo de matrícula (sin iva).");
            System.out.println("3. Calcular el importe total de matrículas realizadas (sin iva).");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcionMenu = teclado.nextInt();

            //----------------------------------------------
            //                 Procesamiento 
            //----------------------------------------------
            
            switch (opcionMenu) {
                case 1:
                    //solicitamos por teclado el IVA para cada tipo de matrícula
                    System.out.print("Ingrese el IVA para el tipo de matrícula 1 (4 - 10 - 21): ");
                    ivaTipo1 = teclado.nextInt();
                    
                    System.out.print("Ingrese el IVA para el tipo de matrícula 2 (4 - 10 - 21): ");
                    ivaTipo2 = teclado.nextInt();
                    
                    System.out.print("Ingrese el IVA para el tipo de matrícula 3 (4 - 10 - 21): ");
                    ivaTipo3 = teclado.nextInt();
                    
                    //hacemos los calculos precio + IVA
                    pvpFitness = FITNESS + (FITNESS * ivaTipo1) / 100;
                    pvpYoga = YOGA + (YOGA * ivaTipo2) / 100;
                    pvpMusc = MUSC + (MUSC * ivaTipo3) / 100;

                    //----------------------------------------------
                    //              Salida de resultados 
                    //----------------------------------------------
                    
                    System.out.println("El PVP de la actividad de Fitness es: " + pvpFitness + "€");
                    System.out.println("El PVP de la actividad de Yoga es: " + pvpYoga + "€");
                    System.out.println("El PVP de la actividad de Musculacion es: " + pvpMusc + "€");
                    break;

                case 2:
                    //solicitamos por teclado el tipo de matrícula 1, 2 o 3
                    System.out.print("Seleccione tipo de matrícula (1. Fitness, 2. Yoga o 3. Musculación): ");
                    tipoMatricula = teclado.nextInt();
                    
                    //solicitamos por teclado el descuento a aplicar
                    System.out.print("Ingrese el % de descuento a aplicar: ");
                    descuento = teclado.nextInt();
                 
                    //usando ahora un IF ELSE modificamos el precio con oferta
                    //se ha elegido IF ELSE en lugar de SWITCH CASE por usar diferentes estructuras de control
                    if (tipoMatricula == 1) {
                        pvpOferta = FITNESS - (FITNESS * descuento) / 100;
                    } else if (tipoMatricula == 2) {
                        pvpOferta = YOGA - (YOGA * descuento) / 100;
                    } else if (tipoMatricula == 3) {
                        pvpOferta = MUSC - (MUSC * descuento) / 100;
                    } else {
                        //si no se ha lelegido 1, 2 o 3 se muestra error por pantalla 
                        System.out.println("Ha introducido un valor de matrícula no válido");
                        //y mediante break salimos del case 2 sin pasar por la salida de resultados
                        break;
                    }

                    //----------------------------------------------
                    //              Salida de resultados 
                    //----------------------------------------------
                    
                    System.out.println("El precio final (sin iva) con descuento para el tipo de matrícula "
                            + tipoMatricula + " es: " + pvpOferta + "€");
                    break;

                case 3:
                    //solicitamos por teclado cantidad de matrículas tipo 1
                    System.out.print("Ingrese las matrículas realizadas para el tipo de matrícula 1 (1. Fitness, 2. Yoga o 3. Musculación): ");
                    totalFitness = teclado.nextInt();
                    //modificamos el acumulador añadiendo la cantidad por el importe sin IVA
                    totalMatriculas += totalFitness * FITNESS;
                    
                    //solicitamos por teclado cantidad de matrículas tipo 2
                    System.out.print("Ingrese las matrículas realizadas para el tipo de matrícula 2 (1. Fitness, 2. Yoga o 3. Musculación): ");
                    totalYoga = teclado.nextInt();
                    //modificamos el acumulador añadiendo la cantidad por el importe sin IVA
                    totalMatriculas += totalYoga * YOGA;
                    
                    //solicitamos por teclado cantidad de matrículas tipo 3
                    System.out.print("Ingrese las matrículas realizadas para el tipo de matrícula 3 (1. Fitness, 2. Yoga o 3. Musculación): ");
                    totalMusc = teclado.nextInt();
                    //modificamos el acumulador añadiendo la cantidad por el importe sin IVA
                    totalMatriculas += totalMusc * MUSC;
                    
                    //----------------------------------------------
                    //              Salida de resultados 
                    //----------------------------------------------  
                    
                    System.out.println("El importe total (sin iva) de las matrículas realizadas es: " 
                                        + totalMatriculas + "€");
                    break;

                case 4:
                    //en caso de introducir 4 mostramos mensaje y salimos con break
                    System.out.println("Saliendo del programa....");
                    break;

                default:
                    //en caso de introducir cualquier otro valor mostramos mensaje de error
                    System.out.println("Opción no válida. Intente de nuevo con un valor válido.");
                    //no se usa break para que se vuelva a ejecutar el bucle y muestre de nuevo el menú

            }

        } while (opcionMenu != 4);

    }
}
