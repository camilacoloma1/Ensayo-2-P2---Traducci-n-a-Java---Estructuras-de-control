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
public class ejercicio3 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int edad;

        System.out.print("Ingrese la edad de la persona: ");
        edad = teclado.nextInt();


        if (edad >= 18) {

            System.out.println("Es mayor de edad.");

        } else {

            System.out.println("Es menor de edad.");

        }


        teclado.close();

    }
}
    

