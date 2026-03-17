import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            Eleicao eleicao = new Eleicao();

            System.out.println("=== SISTEMA DE VOTAÇÃO ===");
            System.out.println("1 - Candidato 1");
            System.out.println("2 - Candidato 2");
            System.out.println("3 - Candidato 3");
            System.out.println("4 - Branco");
            System.out.println("0 - Nulo");
            System.out.println("-1 - Encerrar votação");

            while (!eleicao.encerrada()) {
                System.out.print("\nDigite seu voto: ");
                int opcao = scanner.nextInt();

                if (opcao == -1) {
                    break;
                }

                eleicao.votar(opcao);
            }

            eleicao.mostrarResultado();
        }
    }
}
