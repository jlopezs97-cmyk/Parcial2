/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.notas_y_promedio;
import java.util.Scanner;
/**
 *
 * @author °Jeferson°
 */
public class Notas_y_promedio {

    public static void main(String[] args) {
                Scanner l = new Scanner(System.in);

        double sumaNotas = 0; 
        int cantidadNotasValidas = 0; 

        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingresa la nota " + i + ": ");
            double nota = l.nextDouble();

            if (nota >= 0 && nota <= 4) {
                System.out.println("Reporbado.");
            } else if (nota > 4 && nota <= 7) {
                System.out.println("Regular.");
            } else if (nota > 7 && nota <= 7) {
                System.out.println("Nota promedio.");
            } else if (nota > 7 && nota <= 8) {
                System.out.println("Nota excelente. ");
            } else {
                System.out.println("Ingrese una nota válida (0 a 100).");
                i--; 
                continue; 
            }

            sumaNotas += nota;
            cantidadNotasValidas++;
        }

        double promedioNotas = 0;
        if (cantidadNotasValidas > 0) {
            promedioNotas = sumaNotas / cantidadNotasValidas;
        }

        System.out.println("El promedio de las notas es: " + promedioNotas);

        l.close();
    }
    }

