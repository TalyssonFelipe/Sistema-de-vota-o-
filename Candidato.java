public class Candidato {

    private final String nome;
    private int votos;

    public Candidato(String nome) {
        this.nome = nome;
        this.votos = 0;
    }

    public void votar() {
        votos++;
    }

    public int getVotos() {
        return votos;
    }

    public String getNome() {
        return nome;
    }
}
