import java.util.Scanner;

public class Contador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int parametroUm, parametroDois;

        System.out.print("Digite o primeiro parâmetro: ");
        parametroUm = sc.nextInt();

        System.out.print("Digite o segundo parâmetro: ");
        parametroDois = sc.nextInt();

        System.out.println("===============================");

        try {
            int cont = contagem(parametroUm, parametroDois);
            for (int i = 1; i <= cont; i++) {
                System.out.println("Imprimindo o número " + i);
            }
        } catch (ParametrosInvalidosException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }

    public static int contagem(int parametroUm, int parametroDois) throws ParametrosInvalidosException {
        if (parametroUm > parametroDois) {
            throw new ParametrosInvalidosException("O segundo parâmetro deve ser maior que o primeiro");
        }

        return parametroDois - parametroUm;
    }
}
