package ejercicio1A;
import java.io.BufferedReader;
import java.io.FileReader;

public class sumador {

    public static void main(String[] args) {
        String fichero = args[0];
        int numero = Integer.parseInt(args[1]);
        int suma = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            String lineaLeida;
            while ((lineaLeida = br.readLine()) != null) {
                int numLeido = Integer.parseInt(lineaLeida.trim());
                if (numLeido > numero) {
                    suma += numLeido;
                }
            }
            System.out.println(suma);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
