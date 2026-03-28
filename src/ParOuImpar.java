import java.util.Scanner;

public class ParOuImpar {

    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int num = 0;

        System.out.println("Digite um número: ");
        num = leitura.nextInt();

        if (num % 2 != 0) {
            System.out.println("Seu número é ímpar!!!");
        } else {
            System.out.println("Seu número é par!!!");
        }
    }
}