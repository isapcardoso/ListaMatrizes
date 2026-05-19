package pctListaMatrizes;

import java.util.Scanner;

public class exercicio10 {

    public static void main(String[] args) {

        Scanner receba = new Scanner(System.in);

        int[][] matriz = new int[5][5];

        int somaDiagonal = 0;


        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 5; j++) {

                System.out.print("Digite um valor: ");
                matriz[i][j] = receba.nextInt();
            }
        }

        for (int i = 0; i < 5; i++) {

            somaDiagonal += matriz[i][i];
        }

        System.out.println("\nMATRIZ:");

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 5; j++) {

                System.out.print(matriz[i][j] + " ");
            }

            System.out.println();
        }

        System.out.println("\nSoma da diagonal principal = " + somaDiagonal);

        receba.close();
    }
}