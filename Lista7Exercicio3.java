import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Lista7Exercicio3 {

    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);

        ArrayList<Double> notas = new ArrayList<>();

        double nota;
        double soma = 0;

        // Entrada de dados
        do {
            System.out.print("Digite uma nota (-1 para encerrar): ");
            nota = leia.nextDouble();

            if (nota != -1) {
                notas.add(nota);
            }

        } while (nota != -1);

        // Quantidade de valores
        System.out.println("\nQuantidade de valores lidos: " + notas.size());

        // Valores na ordem digitada
        System.out.println("\nValores na ordem digitada:");

        for (double valor : notas) {
            System.out.print(valor + " ");
        }

        // Valores na ordem inversa
        System.out.println("\n\nValores na ordem inversa:");

        for (int i = notas.size() - 1; i >= 0; i--) {
            System.out.println(notas.get(i));
        }

        // Soma
        for (double valor : notas) {
            soma += valor;
        }

        System.out.println("\nSoma dos valores: " + soma);

        // Média
        double media = soma / notas.size();

        System.out.println("Média dos valores: " + media);

        // Valores acima da média
        int acimaMedia = 0;

        for (double valor : notas) {
            if (valor > media) {
                acimaMedia++;
            }
        }

        System.out.println("Quantidade acima da média: " + acimaMedia);

        // Valores abaixo de 7
        int abaixoSete = 0;

        for (double valor : notas) {
            if (valor < 7) {
                abaixoSete++;
            }
        }

        System.out.println("Quantidade abaixo de 7: " + abaixoSete);

        System.out.println("\nPrograma encerrado.");

        leia.close();
    }
}

