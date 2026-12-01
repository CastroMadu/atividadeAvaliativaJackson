public class RoboOfensivo extends Robo { // aplica a herança utilizando o extends (RoboOfensivo é a classe filha e Robo é a classe mãe)

    public RoboOfensivo(int codigo, String nome, int ataque, int defesa) {
        super(codigo, nome, ataque, defesa);
    }

    public RoboOfensivo(int codigo, String nome, int ataque, int defesa, int energiaAtual, int vitoria, int empate, int derrota, int pontos) {
        super(codigo, nome, ataque, defesa, energiaAtual, vitoria, derrota, empate, pontos);
    }

    // Soma 5 ao ataque só durante o cálculo do golpe
    // @Override
    // public int calcularDano(Robo alvo, int rodada) {
    //     return danoBase(alvo, rodada, 5); // adiciona 5 ao ataque
    // }

    @Override // aplica polimorfismo
     protected int modificaAtaque() { 
        return 5; // + 5 de atq se ofensivo
    }

    // @Override
    // public void receberDano(int dano) {
    //     energiaAtual -= dano;
    //     if (energiaAtual < 0) {
    //         energiaAtual = 0;
    //     }
    // }

    @Override
    public String tipoRobo() {
        return "Ofensivo";
    }
}