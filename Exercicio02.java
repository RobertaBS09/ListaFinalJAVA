import java.text.DecimalFormat;
import java.util.Random;
import java.util.Scanner;

public class Exercicio02 {
    /*
    pegue quantas linhas e colunas vao ter
    gera uma matriz com numeros aleatorios entre -50 e 70
    imprimir a matriz com duas casas decimais
    media da matriz e fazer a impressão da media. ( fazer o duble for para somar os numeros e depois dividir pel onumero de numeros)
    outra matriz, onde se a temperatura da matriz velha for maior que a media, o valor dessa temperatura na nova matriz vira 1 e caso ao contrario vira 0
    imprimir a matriz
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int linha, coluna;
        double media;

        System.out.print("Digite o numero de linhas da matriz-->");
        linha = sc.nextInt();
        System.out.print("Digite o numero de colunas da matriz-->");
        coluna = sc.nextInt();
        System.out.println();

        double[][] matriz = new double[linha][coluna];

        matriz = preencher(linha, coluna);
        imprimir(matriz);
        media=calcularmedia(matriz);
        criarNovaMatriz(matriz,media);
        imprimir(matriz);
    }

    public static double[][] preencher(int linha, int coluna) {
        double[][] matriz = new double[linha][coluna];
        Random rd = new Random();
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = rd.nextDouble(-50, 70);
            }
        }
        return matriz;
    }

    public static void imprimir(double[][] matriz) {
        DecimalFormat df = new DecimalFormat("0.00");
        System.out.println("--------------------------------");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf(df.format(matriz[i][j]) + " ");
            }
            System.out.println();
        }
        System.out.println("--------------------------------");
    }

    public static double calcularmedia(double[][] matriz) {
        double media=0;
        int totalnum=0;
        DecimalFormat df = new DecimalFormat("0.00");
        for (int i = 0; i < matriz.length ; i++) {
            for (int j = 0; j <matriz[i].length ; j++) {
                media+=matriz[i][j];
                totalnum++;
            }

        }
        media=media/totalnum;

        System.out.println();
        System.out.printf("Média da matriz: %.2f",media);
        System.out.println();

        return media;
    }
    public static void  criarNovaMatriz (double [][] matriz, double media){
        for (int i = 0; i < matriz.length ; i++) {
            for (int j = 0; j <matriz[i].length ; j++) {
                if (matriz[i][j]>media){
                    matriz[i][j]=1;
                }
                else{
                    matriz[i][j]=0;
                }
            }

        }

    }


}
