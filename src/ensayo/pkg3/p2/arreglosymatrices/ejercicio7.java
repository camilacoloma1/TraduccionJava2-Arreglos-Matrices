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
public class ejercicio7 {
     public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int matriz[][] = new int[4][4];

        int suma = 0;

        // Ingreso de datos en la matriz
        for (int fila = 0; fila < 4; fila++) {

            for (int columna = 0; columna < 4; columna++) {

                System.out.print("Ingrese el valor de la fila " + fila + 
                                 " columna " + columna + ": ");

                matriz[fila][columna] = teclado.nextInt();

                suma = suma + matriz[fila][columna];

            }

        }

        // Mostrar resultado
        System.out.println("\nSuma total de los elementos: " + suma);

    }
}
