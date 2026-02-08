package ejercicio2A;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;
import java.util.Scanner;

public class lanzador {

    /*
     * Este programa es similar al primer ejercicio, pero ahora lanzamos 3 procesos hijos
     * Cada proceso hijo busca una letra mayuscula aleatoria en el fichero que le indicamos, en este caso texto.txt
     * Cada proceso hijo genera un archivo resultado.txt para mostrar cuantas veces encontro la letra
     * Cuando los prcesos terminan, se suman y se guarda en un ficheron final llamado en este caso total_final.txt
     * Despues de hacer la suma final, se borran todos los archivos temporales que han creado los procesos hijos
     * para no llenar el directorio de archivos cada vez que lancemos el progrma
     */

    public static void main(String[] args) throws IOException, InterruptedException {
        String fichero = "ejercicio2A/texto.txt";
        String clase = "ejercicio2A.contador";
        String classpath = System.getProperty("java.class.path");
        Random rnd = new Random();

        // Lanzamos los 3 prceosos hijos
        for (int i = 0; i < 3; i++) {
            char letraAleatoria = (char) (rnd.nextInt(26) + 'A');
            System.out.println("Lanzando proceso " + i + " para buscar la letra: " + letraAleatoria);

            ProcessBuilder pb = new ProcessBuilder(
                    "java", "-cp", classpath, clase, fichero, String.valueOf(letraAleatoria));
            pb.redirectOutput(new File("resultado_" + i + ".txt"));
            pb.start();
        }

        // Como antes esperamos a que los procesos hijos terminen
        Thread.sleep(2000);

        // Como antes también cogemos los resultados de cada proceso y los sumamos
        int sumaTotal = 0;
        for (int i = 0; i < 3; i++) {
            // Buscamos los archivos temporales que creó cada hijo
            File resultado = new File("resultado_" + i + ".txt");

            if (resultado.exists()) {
                Scanner sc = new Scanner(resultado);
                sumaTotal += sc.nextInt();
                sc.close();

                // Como antes borramos los archivos temporales que si no se llena todo de archivos
                resultado.delete();
            }
        }
        System.out.println("La suma total de las letras encontradas es: " + sumaTotal);

        // Guardamos el resultado final en el fichero
        try (PrintWriter pw = new PrintWriter(new FileWriter("ejercicio2A/total_final.txt"))) {
            pw.println("Resultado final de la suma: " + sumaTotal);
        }
    }
}
