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
public class ejercicio10 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero;
        int suma = 0;
        double promedio;

        for (int i = 1; i <= 10; i++) {

            System.out.print("Ingrese el número " + i + ": ");
            numero = teclado.nextInt();

            suma = suma + numero;
        }

        promedio = (double) suma / 10;

        System.out.println("\nLa suma total es: " + suma);
        System.out.println("El promedio es: " + promedio);

        teclado.close();
    }
}
