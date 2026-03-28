import java.util.Scanner;

public class Fatorial {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int num = leitura.nextInt();

        if (num < 0) {
            System.out.println("Fatorial não existe para números negativos.");
        } else {
            int fatorial = 1;

            for (int i = 1; i <= num; i++) {
                fatorial *= i;
            }

            System.out.println(num + "! = " + fatorial);
        }
    }
}