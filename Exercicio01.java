import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Exercicio01 {
    /*/pegar duas strings uma do pai e uma do filho(nessa ordem) S
    na entrada tem que ser somente ACGT, e o mesmo tamanho S
    converte a entrada para maiuscula .toUpperCase S
    caso nao seja valido mensagem de erro if ....{metodo} else{sout(erro)} 1-metodo S
    comparar posição pro posição dnapai[i] = dnafi[i] 2-metodo
    se nao for iguyais colocar quantos nao sao iguais (naoiguais++) e onde nao sao iguais 3 -0metodo
    porcentagem de similaridade+iguais/total)*1004-metodo
     */

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String dnaPai,dnaFilho;
        int diferentes;
        boolean validacao;
        System.out.print("Digite os genes do DNA do pai -->");
        dnaPai= sc.nextLine();
        System.out.println();
        System.out.print("Digite os genes do DNA do filho -->");
        dnaFilho=sc.nextLine();

       dnaPai= dnaPai.toUpperCase();
        dnaFilho= dnaFilho.toUpperCase();

        validacao = validacao(dnaPai, dnaFilho);
        if (!validacao) {
            // Se a validação falhar, não prosseguimos
            return;
        }
        diferentes= comparacao(dnaPai,dnaFilho);
        similaridade(dnaPai,diferentes);


    }


    public static boolean validacao(String dnaPai, String dnaFilho) {
        // checa tamanhos
        if (dnaPai.length() != dnaFilho.length()) {
            System.out.println("Tamanhos distintos: não é possível comparar");
            return false;
        }

        // checa apenas caracteres válidos
        for (int i = 0; i < dnaPai.length(); i++) {
            char c = dnaPai.charAt(i);
            if (c != 'A' && c != 'C' && c != 'G' && c != 'T') {
                System.out.println("Entrada inválida no DNA do pai: use somente A, C, G e T");
                return false;
            }
        }
        for (int i = 0; i < dnaFilho.length(); i++) {
            char c = dnaFilho.charAt(i);
            if (c != 'A' && c != 'C' && c != 'G' && c != 'T') {
                System.out.println("Entrada inválida no DNA do filho: use somente A, C, G e T");
                return false;
            }
        }

        // tudo ok
        return true;
    }
    public static int comparacao(String dnaPai, String dnaFilho ){
        char [] genespai = dnaPai.toCharArray();
        char []genesFilho = dnaFilho.toCharArray();
        int diferentes=0;
        for (int i=0; i<genespai.length;i++){
                if (genespai[i]!=genesFilho[i]){
                    diferentes++;
                    System.out.println("O valor é diferente na posição "+(i+1));
                }

        }
        if (diferentes>1){
            System.out.println("Numero de genes diferentes: "+diferentes);
        }
        return diferentes;
    }
    public static void similaridade(String dnaPai, int diferentes){
        int similaridade;
        int iguais;
        char [] genespai = dnaPai.toCharArray();
        int total= genespai.length;
        iguais= total-diferentes;
        System.out.println("iguais:" + iguais);
        similaridade=((iguais/total)*100);
        System.out.println("Similaridade = "+similaridade +"%");

    }


}