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
public class ejercicio4 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numeros[] = new int[20];

        int cantidadPares = 0;
        int cantidadImpares = 0;
        int sumaPares = 0;
        int sumaImpares = 0;

        // Ingreso de datos
        for (int i = 0; i < 20; i++) {

            System.out.print("Ingrese el número " + (i + 1) + ": ");
            numeros[i] = teclado.nextInt();

        }

        // Clasificación de números
        for (int i = 0; i < 20; i++) {

            if (numeros[i] % 2 == 0) {

                cantidadPares++;
                sumaPares = sumaPares + numeros[i];

            } else {

                cantidadImpares++;
                sumaImpares = sumaImpares + numeros[i];

            }

        }

        // Mostrar resultados
        System.out.println("\nCantidad de números pares: " + cantidadPares);
        System.out.println("Cantidad de números impares: " + cantidadImpares);
        System.out.println("Suma de los pares: " + sumaPares);
        System.out.println("Suma de los impares: " + sumaImpares);

    }
}
