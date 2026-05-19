package pctListaMatrizes;

import java.util.Scanner;

public class exercicio7 {

    public static void main(String[] args) {

        Scanner receba = new Scanner(System.in);

        int[][] matriz = new int[6][3];

        int maior;
        int menor;

        for (int i = 0; i < 6; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("Digite um valor: ");
                matriz[i][j] = receba.nextInt();
            }
        }

        maior = matriz[0][0];
        menor = matriz[0][0];

        for (int i = 0; i < 6; i++) {

            for (int j = 0; j < 3; j++) {

                if (matriz[i][j] > maior) {

                    maior = matriz[i][j];
                }

                if (matriz[i][j] < menor) {

                    menor = matriz[i][j];
                }
            }
        }

        System.out.println("Maior valor = " + maior);
        System.out.println("Menor valor = " + menor);

        receba.close();
    }
}