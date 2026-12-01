public class RoboDefensivo extends Robo { // aplica a herança utilizando o extends (RoboDefensivo é a classe filha e Robo é a classe mãe)

    public RoboDefensivo(int codigo, String nome, int ataque, int defesa) {
        super(codigo, nome, ataque, defesa);
    }

    public RoboDefensivo(int codigo, String nome, int ataque, int defesa, int energiaAtual, int vitoria, int empate, int derrota, int pontos) {
        super(codigo, nome, ataque, defesa, energiaAtual, vitoria, derrota, empate, pontos);
    }

    @Override // aplica polimorfismo
    protected int RecebeDano(int dano) {
        int danoFinal = dano - 3; // reduz 3 
        if (danoFinal < 2) { danoFinal = 2; } // dano min
        return danoFinal;
    }

    @Override
    public String tipoRobo() {
        return "Defensivo";
    }
}