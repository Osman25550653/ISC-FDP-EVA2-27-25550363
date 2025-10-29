/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva2_break_27;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author osman
 */
public class EVA2_BREAK_27 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int numeroAleatorio = random.nextInt(6); // Número entre 0 y 5
        int intento;

        System.out.println("Adivina el número del 0 al 5. Ingresa -1 para salir.");

        do {
            System.out.print("Tu intento: ");
            intento = scanner.nextInt();

            if (intento == -1) {
                System.out.println("Has salido del juego.");
                break; // Termina el ciclo si el usuario ingresa -1
            }

            if (intento == numeroAleatorio) {
                System.out.println("¡Felicidades! Adivinaste el número.");
                break; // Termina el ciclo si el usuario adivina
            } else {
                System.out.println("Incorrecto, intenta de nuevo.");
            }
        } while (true);

        scanner.close();
        
         
    }
}
