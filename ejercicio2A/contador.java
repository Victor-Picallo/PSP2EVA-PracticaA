package ejercicio2A;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class contador {

    public static void main(String[] args) {
        String fichero = args[0];
        char letraBuscar = args[1].charAt(0);
        int contador = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            int letraLeida;
            while ((letraLeida = br.read()) != -1) {
                if ((char) letraLeida == letraBuscar) {
                    contador++;
                }
            }
            System.out.println(contador);
        } catch (IOException e) {
            System.err.println("Error en el hijo: " + e.getMessage());
        }
    }
    
}
