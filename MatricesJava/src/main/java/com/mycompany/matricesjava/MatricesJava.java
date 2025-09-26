
package com.mycompany.matricesjava;

import java.util.Scanner;
import java.lang.*;
public class MatricesJava {

    public static void main(String[] args) {
        
        System.out.println("Programa para una matriz de parametros ingresados");
        
        Scanner nu = new Scanner(System.in);
        int a, b;
        System.out.println("Escribe los parametros de la matriz");
        System.out.println("Ingresa el numero de filas");
        a = nu.nextInt();
        System.out.println("Ingresa el numero de Columnas");
        b = nu.nextInt();
        
        int tabla[][] = new int[a][b];
        for (int i = 0; i < a; i++) {
            for (int j = 0; j < b; j++) {
                if (i%2 == 0){
                    tabla[i][j] = 10;
                }
                else if (j%2 == 1){
                    tabla[i][j] = 11;
                }
                else {
                    tabla[i][j] = 0; 
                }
            }
        }
        for (int i = 0; i < a; i++) {
            for (int j = 0; j < b; j++) {
                System.out.print(tabla[i][j]+"  ");
            }
            System.out.println("");
        }
    }
}
