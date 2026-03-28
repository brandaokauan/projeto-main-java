import java.util.Scanner;

public class Tabuada {

    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int num = 0;
        System.out.println("========TABUADA========\n");

        System.out.println("Digite um número: ");
        num = leitura.nextInt();

        for (int i = 1; i < 11; i++) {
            int cont =+ i;
            int tabuada = num * i;
            System.out.println(+ num + " X " + i + " = " + tabuada);
        }
    }
}
