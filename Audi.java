import java.util.Scanner;

public class Audi {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double pressao;
        double soma = 0;
        double maiorValor = 0;
        double media;
        int quantidadeLeituras = 0;
         System.out.print("Digite o valor da pressão (0 para encerrar): ");
            pressao = entrada.nextDouble();
        while (pressao !=0) {
            System.out.print("Digite o valor da pressão (0 para encerrar): ");
            pressao = entrada.nextDouble();
            soma += pressao;
            quantidadeLeituras++;
            if (quantidadeLeituras == 1 || pressao > maiorValor) {
                maiorValor = pressao;
            }
        }
        if (quantidadeLeituras > 0) {
            media = soma / quantidadeLeituras;
            System.out.println("Total de leituras: " + quantidadeLeituras);
            System.out.println("Maior valor de pressão: " + maiorValor);
            System.out.println("Média das pressões: " + media);
        } else {
            System.out.println("\nNenhuma leitura foi registrada.");
        }
        entrada.close();
    }
}