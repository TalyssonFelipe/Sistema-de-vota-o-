public class Eleicao {

    private static final int LIMITE_VOTOS = 10;

    private final Candidato candidato1;
    private final Candidato candidato2;
    private final Candidato candidato3;


    private int branco;
    private int nulo;
    private int total;

    public Eleicao() {
        candidato1 = new Candidato("Candidato 1");
        candidato2 = new Candidato("Candidato 2");
        candidato3 = new Candidato("Candidato 3");
        branco = 0;
        nulo = 0;
        total = 0;
    }

    public boolean votar(int opcao) {

        if (total >= LIMITE_VOTOS) {
            return false;
        }

        switch (opcao) {
            case 1 -> candidato1.votar();
            case 2 -> candidato2.votar();
            case 3 -> candidato3.votar();
            case 4 -> branco++;
            case 0 -> nulo++;
            default -> {
                System.out.println("Voto inválido!");
                return true;
            }
        }

        total++;
        return true;
    }

    public void mostrarResultado() {

        System.out.println("\n=== RESULTADO FINAL ===");

        mostrarDadosCandidato(candidato1);
        mostrarDadosCandidato(candidato2);
        mostrarDadosCandidato(candidato3);

        System.out.println("Branco: " + branco);
        System.out.println("Nulo: " + nulo);
        System.out.println("Total de votos: " + total + "/" + LIMITE_VOTOS);

        System.out.println("Vencedor: " + vencedor());
    }

    private void mostrarDadosCandidato(Candidato c) {
        System.out.println(
            c.getNome() + ": " + c.getVotos() +
            " (" + percentual(c.getVotos()) + "%)"
        );
    }

    private double percentual(int votos) {
        if (total == 0) return 0;
        return Math.round((votos * 100.0 / total) * 100.0) / 100.0;
    }

    private String vencedor() {

        int v1 = candidato1.getVotos();
        int v2 = candidato2.getVotos();
        int v3 = candidato3.getVotos();

        int maior = Math.max(v1, Math.max(v2, v3));

        if (maior == v1) return candidato1.getNome();
        if (maior == v2) return candidato2.getNome();
        if (maior == v3) return candidato3.getNome();

        return "Empate";
    }

    public boolean encerrada() {
        return total >= LIMITE_VOTOS;
    }
}

