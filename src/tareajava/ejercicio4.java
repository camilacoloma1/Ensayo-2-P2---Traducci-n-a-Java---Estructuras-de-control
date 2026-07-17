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
public class ejercicio4 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double nota;

        System.out.print("Ingrese la nota del estudiante: ");
        nota = teclado.nextDouble();


        if (nota >= 7) {

            System.out.println("Aprobado.");

        } else {

            System.out.println("Reprobado.");

        }


        teclado.close();

    }
}
    
    

