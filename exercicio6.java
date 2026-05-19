package pctListaMatrizes;

import java.util.Scanner;

public class exercicio6 {

    public static void main(String[] args) {

        Scanner receba = new Scanner(System.in);

        int[][] matriz = new int[5][2];

        int soma = 0;
        double media;

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 2; j++) {

                System.out.print("Digite um valor: ");
                matriz[i][j] = receba.nextInt();

                soma += matriz[i][j];
            }
        }

        media = (double) soma / 10;

        System.out.println("Média = " + media);

        receba.close();
    }
}
