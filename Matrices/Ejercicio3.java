import java.util.Scanner;

/**
 * @author Steeven Alexander Calero Celi
 */
public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[15];
        int mayor;
        int menor;
        int posicionMayor = 0;
        int posicionMenor = 0;

        for (int i = 1; i < numeros.length; i++) {
            System.out.print("Ingrese el número " + (i) + ": ");
            numeros[i] = entrada.nextInt();
        }

        mayor = numeros[1];
        menor = numeros[1];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
                posicionMayor = i;
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
                posicionMenor = i;
            }
        }

        System.out.println("Número mayor: " + mayor);
        System.out.println("Posición del mayor: " + posicionMayor);
        System.out.println("Número menor: " + menor);
        System.out.println("Posición del menor: " + posicionMenor);
        entrada.close();
    }
}
