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
public class ejercicio5 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numeros[] = new int[12];

        // Ingreso y modificación de datos
        for (int i = 0; i < 12; i++) {

            System.out.print("Ingrese un número positivo para la posición " + i + ": ");
            int numero = teclado.nextInt();

            numeros[i] = numero + i;

        }

        // Mostrar arreglo modificado
        System.out.println("\nArreglo resultante:");

        for (int i = 0; i < 12; i++) {

            System.out.println("Posición " + i + ": " + numeros[i]);

        }

    }
}
