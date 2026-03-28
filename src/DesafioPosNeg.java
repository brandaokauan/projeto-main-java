import java.util.Scanner;

public class DesafioPosNeg {

    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int num = 0;

        System.out.println("Digite um número: ");
        num = leitura.nextInt();

        if (num > 0) {
            System.out.println("Seu número é positivo!");
        } else {
            System.out.println("Seu número é negativo!");
        }

    }
}
