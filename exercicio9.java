package pctListaMatrizes;

import java.util.Scanner;

public class exercicio9 {

    public static void main(String[] args) {

        Scanner receba = new Scanner(System.in);

        int[][] matriz1 = new int[5][2];
        int[][] matriz2 = new int[5][2];
        int[][] matriz3 = new int[5][2];

        System.out.println("MATRIZ 1");

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 2; j++) {

                System.out.print("Digite um valor: ");
                matriz1[i][j] = receba.nextInt();
            }
        }

        System.out.println("\nMATRIZ 2");

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 2; j++) {

                System.out.print("Digite um valor: ");
                matriz2[i][j] = receba.nextInt();
            }
        }

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 2; j++) {

                matriz3[i][j] = matriz1[i][j] + matriz2[i][j];
            }
        }

        System.out.println("\nMATRIZ RESULTANTE");

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 2; j++) {

                System.out.print(matriz3[i][j] + " ");
            }

            System.out.println();
        }

        receba.close();
    }
}
