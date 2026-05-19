package pctListaMatrizes;

import java.util.Scanner;

public class exercicio3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[3][3];

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("Digite um valor: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < 3; i++) {

            int soma = 0;

            for (int j = 0; j < 3; j++) {

                soma += matriz[i][j];
            }

            System.out.println("Soma Linha " + (i + 1) + " = " + soma);
        }

        sc.close();
    }
}