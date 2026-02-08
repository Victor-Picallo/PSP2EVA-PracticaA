package ejercicio1A;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class lanzador {

    /*
     * Pedimos al usuario un numero a partir del cual sumar
     * Creamos un proceso para cada uno de los 4 ficheros
     * Cada proceso ejecuta la clase sumador, al que le pasamos el nombre del fichero y el numero a partir del cual sumar
     * Cada proceso guarda su resultado en un archivo .txt llamado res.txt
     * Y el resultado de la suma final se muestra en la consola
     * Despues de hacer la suma final, se borran todos los archivos temporales que han creado los procesos hijos
     * para no llenar el directorio de archivos cada vez que lancemos el progrma
     */

    public static void main(String[] args) throws IOException, InterruptedException {
        // Pedimos el numero a partir del cual sumar
        Scanner sc1 = new Scanner(System.in);
        System.out.print("Introduce el numero a patir del cual sumar: ");
        int numero = sc1.nextInt();

        // Filtro para que el numero sea positivo
        while (numero < 0) {
            System.out.print("Por favor, introduce un numero positivo: ");
            numero = sc1.nextInt();
        }
        sc1.close();

        String[] ficheros = { "ejercicio1A/informatica.txt",
                "ejercicio1A/gerencia.txt",
                "ejercicio1A/contabilidad.txt",
                "ejercicio1A/comercio.txt" };
        String clase = "ejercicio1A.sumador";
        String classpath = System.getProperty("java.class.path");

        // Crea un proceso para cada fichero
        for (int i = 0; i < ficheros.length; i++) {
            ProcessBuilder pb = new ProcessBuilder(
                    "java", "-cp", classpath, clase, ficheros[i], String.valueOf(numero));
            // Crea un archivo para cada guardar el resultado de cada proceso
            pb.redirectOutput(new File("res" + i + ".txt"));
            pb.start();
        }

        // Se usa para esperar a que los porcesos terminen
        Thread.sleep(3000);

        // Cogemos todos los resultador de los procesos y los sumamos
        int sumaTotal = 0; 
        for (int i = 0; i < ficheros.length; i++) {
            File res = new File("res" + i + ".txt");
            if (res.exists()) {
                Scanner sc2 = new Scanner(res);
                sumaTotal += sc2.nextInt();
                sc2.close();

                // Para borrar los archivos temporales que si no se llena todo de archivos
                res.delete();
            }
        }

        System.out.println("Suma total de los 4 ficheros: " + sumaTotal);
    }

}
