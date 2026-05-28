import java.util.Scanner;

public class Matriz02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int maiorNumero = 0, posicaoLinha = 0, posicaoColuna = 0;
        int[][] matriz = new int[2][2];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.println("Insira um número: ");
                matriz[i][j] = sc.nextInt();

                if (matriz[i][j] > maiorNumero) {
                    maiorNumero = matriz[i][j];
                    posicaoLinha = i;
                    posicaoColuna = j;
                }
            }
        }

        System.out.println("Finalizando a leitura...");

        System.out.println("Maior número: " + maiorNumero + " na linha " + posicaoLinha + " coluna " + posicaoColuna);

        sc.close();
    }
}
