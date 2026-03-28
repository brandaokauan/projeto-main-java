import java.util.Scanner;

public class CalculandoAreas {

    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        int escolhauUsuario = 0;
        double areaUsuQua = 0;
        double areaUsuCir = 0;

        System.out.println("========-CALCULANDO ÁREAS-======== \n");

        System.out.println("1. Calcular área do quadrado");
        System.out.println("2. Calcular área do círculo");
        System.out.println("Escolha uma das opções: ");
        escolhauUsuario = leitura.nextInt();

        if (escolhauUsuario == 1) {
            System.out.println("Digite o tamanho de um dos lados do quadrado: ");
            areaUsuQua = leitura.nextDouble();
            double calculandoQuadrado = areaUsuQua * 4;
            System.out.println("A área do seu quadrado é " + calculandoQuadrado);
        } else if (escolhauUsuario == 2) {
            System.out.println("Digite o raio do círculo: ");
            areaUsuCir = leitura.nextDouble();
            double calculoCirculoRaio = 3.14 * ((areaUsuCir) * (areaUsuCir));
            System.out.println("A área do seu círculo é " +calculoCirculoRaio);
        }
    }
}