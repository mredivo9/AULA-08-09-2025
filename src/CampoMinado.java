import java.util.Random;
import java.util.Scanner;

public class CampoMinado {

    public static void main(String[] args) {

        int linha = 10;
        int coluna = 10;
        Random sortear = new Random();

        char[][] campo = new char[linha][coluna];

        for (int i = 0; i < linha; i++) {

            for (int j = 0; j < coluna; j++) {
                campo[i][j] = '*';
                System.out.print(" * ");
            }
            System.out.println(" ");
        }
        Scanner sc = new Scanner(System.in);

        System.out.println("Quantas bombas vamos adicionar");
        int quantidade = sc.nextInt();

        int plantada = 0;

        while (plantada < quantidade) {
            int linhaSorteio = sortear.nextInt(linha);
            int colunaSorteada = sortear.nextInt(coluna);

            char valorPosicao = campo[linhaSorteio][colunaSorteada];

            if (valorPosicao == '*'){
                System.out.println("Adicionar nas coordenadas " + linhaSorteio + "*" + colunaSorteada);
            }


            System.out.println("Linha sorteada é " + linhaSorteio);


        }
    }
}

