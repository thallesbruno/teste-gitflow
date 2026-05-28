import java.util.Scanner;

public class Matriz01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contadorMaiorQueDez = 0;
        int[][] matriz = new int[2][2];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.println("Insira um número: ");
                matriz[i][j] = sc.nextInt();

                if (matriz[i][j] > 10) {
                    contadorMaiorQueDez++;
                }
            }
        }

        System.out.println("Finalizando a leitura...");

        System.out.println("Quantidade de valores maiores que 10: " + contadorMaiorQueDez);

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.println(matriz[i][j]);
            }
        }

        sc.close();    
    }
}
