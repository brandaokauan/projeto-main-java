import java.util.Scanner;

public class ComparandoNum {

    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int num1 = 0 ;
        int num2 = 0;

        System.out.println("Digite um número inteiro: ");
        num1 = leitura.nextInt();
        System.out.println("Digite outro número inteiro: ");
        num2 = leitura.nextInt();

        if (num1 == num2) {
            System.out.println("Seus números são iguais!!!");
        } else {
            System.out.println("Seus números são diferentes!!!");
        } if (num1 > num2) {
            System.out.println("O número " + num1 + " é o maior!!!");
        } else {
            System.out.println("O número " + num2 + " é o maior!!!");
        }
    }
}