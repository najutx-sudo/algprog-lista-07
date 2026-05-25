
import java.util.ArrayList;
import java.util.Scanner;

public class Lista7Exercicio1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Lista para armazenar as temperaturas
        ArrayList<Double> temperaturas = new ArrayList<Double>();

        // Vetor com os nomes dos meses
        String[] meses = {
            "Janeiro",
            "Fevereiro",
            "Março",
            "Abril",
            "Maio",
            "Junho",
            "Julho",
            "Agosto",
            "Setembro",
            "Outubro",
            "Novembro",
            "Dezembro"
        };

        // Entrada das temperaturas
        for (int i = 0; i < 12; i++) {

            System.out.println("Digite a temperatura média de " + meses[i] + ":");

            double temperatura = sc.nextDouble();

            temperaturas.add(temperatura);
        }

        // Soma das temperaturas
        double soma = 0;

        for (double temperatura : temperaturas) {

            soma += temperatura;
        }

        // Média anual
        double mediaAnual = soma / temperaturas.size();

        System.out.printf("\nMédia anual das temperaturas: %.2f ºC\n", mediaAnual);

        // Mostrar temperaturas acima da média
        System.out.println("\nMeses com temperatura acima da média anual:");

        for (int i = 0; i < temperaturas.size(); i++) {

            if (temperaturas.get(i) > mediaAnual) {

                System.out.println(
                    meses[i] + " - " + temperaturas.get(i) + " ºC"
                );
            }
        }

        sc.close();
    }
}