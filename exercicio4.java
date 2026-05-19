package pctListaMatrizes;

import java.util.Scanner;

public class exercicio4 {

    public static void main(String[] args) {

        Scanner receba = new Scanner(System.in);

        int[][] matriz = new int[5][5];

        int somaTotal = 0;

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 5; j++) {

                System.out.print("Digite um número: ");
                matriz[i][j] = receba.nextInt();

                somaTotal += matriz[i][j];
            }
        }

        System.out.println("\nSoma total = " + somaTotal);

        for (int j = 0; j < 5; j++) {

            int somaColuna = 0;

            for (int i = 0; i < 5; i++) {

                somaColuna += matriz[i][j];
            }

            System.out.println("Soma da coluna " + (j + 1) + " = " + somaColuna);
        }

        for (int i = 0; i < 5; i++) {

            int somaLinha = 0;

            for (int j = 0; j < 5; j++) {

                somaLinha += matriz[i][j];
            }

            System.out.println("Soma da linha " + (i + 1) + " = " + somaLinha);
        }

        receba.close();
    }
}