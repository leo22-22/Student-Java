import java.util.Scanner;

public class matrizQM {
    public static void main(String args[]){
        Scanner l = new Scanner(System.in);
        int[][] matriz = new int[3][3];
        int i,j;
        
        for(i=0;i<matriz.length;i++){
            for(j=0;j<matriz[i].length;j++){
                matriz[i][j] = l.nextInt();
            }
        }
        matriz= geraMatrizQuadrada(matriz);
        System.out.println("Matriz Quadrada: ");
        for(i=0;i<matriz.length;i++){
            for(j=0;j<matriz[i].length;j++){
                System.out.print(matriz[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("Verifica se é quadrado mágico: ");
        verificaQM(matriz);
        l.close();
    }
    public static int[][] geraMatrizQuadrada(int[][] matriz){
        int i,j;
        for(i=0;i<matriz.length;i++){
            for(j=0;j<matriz[i].length;j++){
                matriz[i][j] = matriz[i][j] * matriz[i][j];        
            }
        }
        return matriz;
    }

    public static void verificaQM(int[][] matriz) {
        int i, j;
        int somaLinha = 0, somaColuna = 0, somaDiagonal1 = 0, somaDiagonal2 = 0;

        // Soma da primeira linha como referência
        int somaReferencia = 0;
        for (j = 0; j < matriz[0].length; j++) {
            somaReferencia += matriz[0][j];
        }

        // Verifica soma das linhas e colunas
        for (i = 0; i < matriz.length; i++) {
            somaLinha = 0;
            somaColuna = 0;
            for (j = 0; j < matriz[i].length; j++) {
                somaLinha += matriz[i][j];
                somaColuna += matriz[j][i];
            }
            if (somaLinha != somaReferencia || somaColuna != somaReferencia) {
                System.out.println(false);
                return;
            }
        }

        // Verifica soma das diagonais
        for (i = 0; i < matriz.length; i++) {
            somaDiagonal1 += matriz[i][i];
            somaDiagonal2 += matriz[i][matriz.length - 1 - i];
        }

        if (somaDiagonal1 != somaReferencia || somaDiagonal2 != somaReferencia) {
            System.out.println(false);
            return;
        }

        // Se todas as condições forem atendidas
        System.out.println(true);
    }
}
