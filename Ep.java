import java.util.Scanner;
public class Ep {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double meta,deposito,atual;
        int meses = 0;
        System.out.println("digite o valor atual : ");
        atual=entrada.nextDouble();
        System.out.println("Digite o quanto ira depositar: ");
        deposito=entrada.nextDouble();
        System.out.println("Digite a meta: ");
        meta=entrada.nextDouble();
       while(atual < meta){
        atual+=deposito;
        meses++;
       }
       System.out.println(meses);
        entrada.close();
    }
   
}
