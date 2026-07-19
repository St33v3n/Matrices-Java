import java.util.Scanner;

/**
 * @author Steeven Alexander Calero Celi
 */
public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double[] numeros = new double[10];
        double suma = 0;
        double promedio;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese el número real " + (i + 1) + ": ");
            numeros[i] = entrada.nextDouble();
            suma = suma + numeros[i];
        }

        promedio = suma / numeros.length;
        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + promedio);
        entrada.close();
    }
}
