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
public class ejercicio2 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double numeros[] = new double[10];
        double suma = 0;
        double promedio;

        for (int i = 0; i < 10; i++) {

            System.out.print("Ingrese el número " + (i + 1) + ": ");
            numeros[i] = teclado.nextDouble();

            suma = suma + numeros[i];

        }

        // Cálculo del promedio
        promedio = suma / 10;

        // Mostrar resultados
        System.out.println("\nSuma total: " + suma);
        System.out.println("Promedio: " + promedio);

    }
}
