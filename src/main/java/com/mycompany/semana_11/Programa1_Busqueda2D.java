/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana_11;

/**
 *
 * @author DELL
 */
public class Programa1_Busqueda2D {

    public static void main(String[] args) {
        int[][] matriz = {
            {9, 8, 5},
            {0, 16, 2},
            {7, 6, 16}
        };

        int buscado = 16;
        buscarValor(matriz, buscado);
    }
    
    static void buscarValor(int[][] matriz, int valorBuscado) {
        boolean seEncontroValor = false;
        
        for (int x = 0; x < matriz.length; x++) {
            for (int y = 0; y < matriz.length; y++) {
                if (matriz[x][y] == valorBuscado) {
                    System.out.println("El valor " + valorBuscado + " se encontro en la posicion: "+"[" +x+", "+y+"]");
                    seEncontroValor = true;
                }
            }
        }
        
        if(seEncontroValor == false){
            System.out.println("El valor " + valorBuscado + " no se encontro. "+ "[-1,-1]");
        }
    }
}
