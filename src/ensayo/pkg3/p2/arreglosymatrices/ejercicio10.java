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
public class ejercicio10 {
     public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int matriz[][] = new int[3][5];

        // Ingreso y modificación de datos
        for (int fila = 0; fila < 3; fila++) {

            for (int columna = 0; columna < 5; columna++) {

                System.out.print("Ingrese el valor de la fila " + fila +
                                 " columna " + columna + ": ");

                int numero = teclado.nextInt();

                matriz[fila][columna] = numero + (fila * columna);

            }

        }

        // Mostrar matriz modificada
        System.out.println("\nMatriz resultante:");

        for (int fila = 0; fila < 3; fila++) {

            for (int columna = 0; columna < 5; columna++) {

                System.out.print(matriz[fila][columna] + "\t");

            }

            System.out.println();

        }

    }
}
