/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana_11;

import java.util.Arrays;

/**
 *
 * @author DELL
 */
public class Programa2_Ordenacion2D {

    public static void main(String[] args) {
        int[][] matriz = {
            {1, 0, 7},
            {9, 7, 1},
            {12, 8, 4}
        };

        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        int filaOrdenar = 2;

        ordenarFila(matriz, filaOrdenar);

        System.out.println("\nMatriz con la fila " + filaOrdenar + " ordenada:");
        imprimirMatriz(matriz);
    }
    
    static void ordenarFila(int[][] matriz, int fila) {
        int n = matriz[fila].length;
        for (int x = 0; x < n - 1; x++) {
            for (int y = 0; y < n - x - 1; y++) {
                if (matriz[fila][y] > matriz[fila][y + 1]) {
                    // Intercambio
                    int temp = matriz[fila][y];
                    matriz[fila][y] = matriz[fila][y + 1];
                    matriz[fila][y + 1] = temp;
                }
            }
        }
    }

    static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            System.out.println(Arrays.toString(fila));
        }
    }
}
