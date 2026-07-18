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
public class ejercicio8 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int matriz[][] = new int[4][4];

        int sumaDiagonal = 0;

        // Ingreso de datos en la matriz
        for (int fila = 0; fila < 4; fila++) {

            for (int columna = 0; columna < 4; columna++) {

                System.out.print("Ingrese el valor de la fila " + fila + 
                                 " columna " + columna + ": ");

                matriz[fila][columna] = teclado.nextInt();

            }

        }

        // Mostrar diagonal principal
        System.out.println("\nElementos de la diagonal principal:");

        for (int i = 0; i < 4; i++) {

            System.out.println(matriz[i][i]);

            sumaDiagonal = sumaDiagonal + matriz[i][i];

        }

        // Mostrar suma de la diagonal
        System.out.println("\nSuma de la diagonal principal: " + sumaDiagonal);

    }
}
