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
public class ejercicio8 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String contraseña;

        do {

            System.out.print("Ingrese la contraseña: ");
            contraseña = teclado.nextLine();

        } while (!contraseña.equals("java2026"));

        System.out.println("Acceso concedido.");

        teclado.close();
    }
}
