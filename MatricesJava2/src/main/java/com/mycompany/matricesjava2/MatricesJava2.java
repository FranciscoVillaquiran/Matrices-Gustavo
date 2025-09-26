
package com.mycompany.matricesjava2;

import java.util.Scanner;
import java.lang.*;
public class MatricesJava2 {

    public static void main(String[] args) {
        System.out.println("Programa que permite ingresar la cantidad estudiantes, sus asignaturas y sus notas");
        
        Scanner nu = new Scanner(System.in);
        int a, b;
        double c = 0;
        double d = 0;
        System.out.println("Ingrese la cantidad de estudiantes y sus asignaturas");
        System.out.println("Cantidad de estudiantes:");
        a = nu.nextInt();
        if (a<=0) {
            System.out.println("Error, dato no válido");
            return;
        }
        System.out.println("Cantidad de asignaturas");
        b = nu.nextInt();
        if (b<=0) {
            System.out.println("Error, dato no válido");
            return;
        }
        double promedio[] = new double[a];
        double tabla[][] = new double[a][b];
        for (int i = 0; i < a; i++) {
            for (int j = 0; j < b; j++) {
                System.out.println("Ingresa las notas del estudiante "+(i+1)+" (En escala de 1 a 10)");
                tabla[i][j] = nu.nextInt();
            }
        }
        for (int i = 0; i < a; i++) {
            for (int j = 0; j < b; j++) {
                c += tabla[i][j];
                   if (j==(b-1)){
                    promedio[i]=(c/b);
                    c = 0;
                }
        }
    }
        System.out.println("La tabla de notas es: ");
        System.out.println("                Math    Inglés     Fisica");
        for (int i = 0; i < a; i++) {
            System.out.print("Estudiante "+(i+1)+" :  ");
            for (int j = 0; j < b; j++) {
                System.out.print(tabla[i][j]+"       ");
            }
            System.out.println();
        }
        for (int i = 0; i < a; i++) {
            System.out.print("El promedio del estudiante: "+(i+1)+" es: "+promedio[i]);
            System.out.println();
        }
        double mayor = promedio[0];
        double menor = promedio[0];
        for (int i = 0; i < a; i++) {
            if (promedio[i]>mayor){
                mayor = promedio[i];
            }
            if (promedio[i]<menor) {
                menor = promedio[i];
            }
        }
        System.out.println("El promedio mayor es: "+mayor+" y el promedio menor es: "+menor);
    }
}
