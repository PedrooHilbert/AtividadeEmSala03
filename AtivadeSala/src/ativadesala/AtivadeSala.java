/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ativadesala;

import java.util.Scanner;

/**
 *
 * @author Pedro
 */
public class AtivadeSala {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

        // Lendo dimensões da matriz
        System.out.print("Digite o número de linhas (n): ");
        int n = sc.nextInt();

        System.out.print("Digite o número de colunas (m): ");
        int m = sc.nextInt();

        int[][] matriz = new int[n][m];

        // Lendo os elementos da matriz
        System.out.println("Digite os elementos da matriz:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matriz[i][j] = sc.nextInt();
            }
        }

        // Imprimindo matriz original
        System.out.println("\nMatriz original:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        // Imprimindo matriz transposta
        System.out.println("\nMatriz transposta:");
        for (int j = 0; j < m; j++) {
            for (int i = 0; i < n; i++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
    
}
