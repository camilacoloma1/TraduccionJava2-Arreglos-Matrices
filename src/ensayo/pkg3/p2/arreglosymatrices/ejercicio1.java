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
public class ejercicio1 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int arreglo[] = new int[10];

        // Ingreso de datos
        for (int i = 0; i < 10; i++) {

            System.out.print("Ingrese el número para la posición " + i + ": ");
            arreglo[i] = teclado.nextInt();

        }

        // Mostrar valores almacenados
        System.out.println("\nValores del arreglo:");

        for (int i = 0; i < 10; i++) {

            System.out.println("Posición " + i + ": " + arreglo[i]);

        }

    }
}
    
