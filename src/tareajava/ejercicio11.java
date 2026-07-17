/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tareajava;
import java.util.Scanner;
/**
 *
 * @author Camila Coloma
 */
public class ejercicio11 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero;
        int mayor;
        int menor;

        System.out.print("Ingrese el número 1: ");
        numero = teclado.nextInt();

        mayor = numero;
        menor = numero;

        for (int i = 2; i <= 10; i++) {

            System.out.print("Ingrese el número " + i + ": ");
            numero = teclado.nextInt();

            if (numero > mayor) {
                mayor = numero;
            }

            if (numero < menor) {
                menor = numero;
            }
        }

        System.out.println("\nNúmero mayor: " + mayor);
        System.out.println("Número menor: " + menor);

        teclado.close();
    }
}
