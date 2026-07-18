/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ensayo.pkg3.p2.arreglosymatrices;
import java.util.Scanner;
/**
 *
 * @author Camila Coloma
 */
public class ejercicio3 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numeros[] = new int[15];

        int mayor;
        int menor;
        int posicionMayor = 0;
        int posicionMenor = 0;

        // Ingreso de datos
        for (int i = 0; i < 15; i++) {

            System.out.print("Ingrese el número " + (i + 1) + ": ");
            numeros[i] = teclado.nextInt();

        }

        // Inicialización del mayor y menor
        mayor = numeros[0];
        menor = numeros[0];

        // Búsqueda del mayor y menor
        for (int i = 1; i < 15; i++) {

            if (numeros[i] > mayor) {

                mayor = numeros[i];
                posicionMayor = i;

            }

            if (numeros[i] < menor) {

                menor = numeros[i];
                posicionMenor = i;

            }

        }

        System.out.println("\nNúmero mayor: " + mayor);
        System.out.println("Posición del mayor: " + posicionMayor);

        System.out.println("Número menor: " + menor);
        System.out.println("Posición del menor: " + posicionMenor);

    }
}
