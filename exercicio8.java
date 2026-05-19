package pctListaMatrizes;

import java.util.Scanner;

public class exercicio8 {

    public static void main(String[] args) {

        Scanner receba = new Scanner(System.in);

        int[][] matriz = new int[3][3];
        int[][] invertida = new int[3][3];

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("Digite um valor: ");
                matriz[i][j] = receba.nextInt();
            }
        }

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                invertida[j][i] = matriz[i][j];
            }
        }

        System.out.println("\nMatriz Invertida:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(invertida[i][j] + " ");
            }

            System.out.println();
        }

        receba.close();
    }
}