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
public class ejercicio2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int numero1;
        int numero2;

        int suma;
        int resta;
        int multiplicacion;
        int residuo;
        double division;


        System.out.print("Ingrese el primer número: ");
        numero1 = teclado.nextInt();

        System.out.print("Ingrese el segundo número: ");
        numero2 = teclado.nextInt();


        suma = numero1 + numero2;
        resta = numero1 - numero2;
        multiplicacion = numero1 * numero2;
        division = (double) numero1 / numero2;
        residuo = numero1 % numero2;


        System.out.println("\n===== RESULTADOS =====");
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicacion);
        System.out.println("División: " + division);
        System.out.println("Residuo: " + residuo);


        teclado.close();
        
    }
    
}
