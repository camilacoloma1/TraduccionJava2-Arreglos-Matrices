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
public class ejercicio9 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int matriz[][] = new int[5][5];

        int mayor;
        int menor;

        // Ingreso de datos en la matriz
        for (int fila = 0; fila < 5; fila++) {

            for (int columna = 0; columna < 5; columna++) {

                System.out.print("Ingrese el valor de la fila " + fila +
                                 " columna " + columna + ": ");

                matriz[fila][columna] = teclado.nextInt();

            }
        }
        mayor = matriz[0][0];
        menor = matriz[0][0];

        // Buscar mayor y menor
        for (int fila = 0; fila < 5; fila++) {

            for (int columna = 0; columna < 5; columna++) {

                if (matriz[fila][columna] > mayor) {

                    mayor = matriz[fila][columna];

                }

                if (matriz[fila][columna] < menor) {

                    menor = matriz[fila][columna];

                }

            }

        }

        // Mostrar resultados
        System.out.println("\nMayor valor de la matriz: " + mayor);
        System.out.println("Menor valor de la matriz: " + menor);

    }
}

