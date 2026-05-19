package pctListaMatrizes;

import java.util.Scanner;

public class exercicio5 {

    public static void main(String[] args) {

        Scanner receba = new Scanner(System.in);

        int[][] matriz = new int[4][3];

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("Digite um valor: ");
                matriz[i][j] = receba.nextInt();
            }
        }

        System.out.print("Digite o valor que deseja procurar: ");
        int valor = receba.nextInt();

        boolean encontrado = false;

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 3; j++) {

                if (matriz[i][j] == valor) {

                    encontrado = true;
                }
            }
        }

        if (encontrado) {

            System.out.println("O valor se encontra na matriz");

        } else {

            System.out.println("O valor NÃO se encontra na matriz");
        }

        receba.close();
    }
}