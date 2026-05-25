import java.util.ArrayList;
import java.util.Scanner;

public class Lista7Exercicio4 {
    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);

        ArrayList<Double> salarios = new ArrayList<>();

        int[] contadores = new int[9];

        char continuar;

        do {

            System.out.print("Digite o valor das vendas brutas: ");
            double vendas = leia.nextDouble();

            // Cálculo do salário
            double salario = 200 + (vendas * 0.09);

            salarios.add(salario);

            // Descobrir faixa salarial
            int faixa = (int) salario / 100 - 2;

            if (faixa >= 0 && faixa < 8) {
                contadores[faixa]++;
            } else {
                contadores[8]++;
            }

            System.out.print("Deseja cadastrar outro vendedor? (S/N): ");
            continuar = leia.next().charAt(0);

        } while (continuar == 'S' || continuar == 's');

        // Exibição dos resultados
        System.out.println("\nQuantidade de vendedores por faixa salarial:");

        System.out.println("$200 - $299 = " + contadores[0]);
        System.out.println("$300 - $399 = " + contadores[1]);
        System.out.println("$400 - $499 = " + contadores[2]);
        System.out.println("$500 - $599 = " + contadores[3]);
        System.out.println("$600 - $699 = " + contadores[4]);
        System.out.println("$700 - $799 = " + contadores[5]);
        System.out.println("$800 - $899 = " + contadores[6]);
        System.out.println("$900 - $999 = " + contadores[7]);
        System.out.println("$1000 em diante = " + contadores[8]);

        leia.close();
    }
}