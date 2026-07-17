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
public class ejercicio9 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero;

        System.out.print("Ingrese un número entero: ");
        numero = teclado.nextInt();

        System.out.println("\nTabla de multiplicar del " + numero + ":");

        for (int i = 1; i <= 12; i++) {

            System.out.println(numero + " x " + i + " = " + (numero * i));

        }

        teclado.close();
    }   
}
