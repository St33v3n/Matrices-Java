import java.util.Scanner;

/**
 * @author Steeven Alexander Calero Celi
 */
public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[][] matriz = new int[4][4];
        int suma = 0;

        for (int fila = 0; fila < matriz.length; fila++) {
            for (int columna = 0; columna < matriz[fila].length; columna++) {
                System.out.print("Ingrese el valor [" + fila + "][" + columna + "]: ");
                matriz[fila][columna] = entrada.nextInt();
                suma = suma + matriz[fila][columna];
            }
        }

        System.out.println("Suma total de los elementos: " + suma);
        entrada.close();
    }
}
