public class RoboEquilibrado extends Robo { // aplica a herança utilizando o extends (RoboEquilibrado é a classe filha e Robo é a classe mãe)

    public RoboEquilibrado(int codigo, String nome, int ataque, int defesa) {
        super(codigo, nome, ataque, defesa);
    }
    public RoboEquilibrado(int codigo, String nome, int ataque, int defesa, int energiaAtual, int vitoria, int empate, int derrota, int pontos) {
        super(codigo, nome, ataque, defesa, energiaAtual, vitoria, derrota, empate, pontos);
    }

    // @Override
    // public int calcularDano(Robo alvo, int rodada) {
    //     return danoBase(alvo, rodada, 0);
    // }

    // @Override
    // public void receberDano(int dano) {
    //     energiaAtual -= dano;
    //     if (energiaAtual < 0) {
    //         energiaAtual = 0;
    //     }
    // }

    @Override
    public String tipoRobo() {
        return "Equilibrado";
    }
}