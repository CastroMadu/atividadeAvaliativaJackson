public abstract class Robo { // classe abstrata 
    private int codigo; // aqui utiliza o encapsulamento
    private String nome;
    private int ataque; 
    private int defesa;
    private int energiaAtual;
    private int vitoria; 
    private int derrota;
    private int empate;
    private int pontos;

    protected Robo(int codigo, String nome, int ataque, int defesa){
        this.codigo = codigo; 
        this.nome = nome; 
        this.ataque = ataque; 
        this.defesa = defesa;
        this.energiaAtual = 100;
        this.vitoria = 0; 
        this.derrota = 0; 
        this.empate = 0;
        this.pontos = 0; 
    }

    // salva de acordo com o banco 
    protected Robo(int codigo, String nome, int ataque, int defesa, int energiaAtual, int vitoria, int derrota, int empate, int pontos){
        this.codigo = codigo; 
        this.nome = nome; 
        this.ataque = ataque; 
        this.defesa = defesa;
        this.energiaAtual = energiaAtual;
        this.vitoria = vitoria; 
        this.derrota = derrota; 
        this.empate = empate;
        this.pontos = pontos; 
    }

    public int getCodigo() { 
        return codigo;
    }
    public String getNome() { 
        return nome;
    }
    public int getAtaque() { 
        return ataque; 
    }
    public int getDefesa() {
         return defesa; 
    }
    public int getEnergiaAtual() { 
        return energiaAtual; 
    }
    public int getVitoria() { 
        return vitoria; 
    }
    public int getDerrota() {
         return derrota; 
    }
    public int getEmpate() {
         return empate; 
    }
    public int getPontos() {
         return pontos; 
    }

    protected int modificaAtaque() { // do robo ofensivo 
        return 0; 
    }

    protected int RecebeDano(int dano) { // do robo defensivo
        return dano; 
    }

    public abstract String tipoRobo();

    public int calcularDano(Robo alvo, int rodada) {
        int ataqueEfetivo = this.ataque + modificaAtaque();
        int dano = ataqueEfetivo - alvo.defesa;
        if (dano < 5) { // dano menor q 5 ou negativo = 5
            dano = 5;
        }
        if (rodada % 2 == 0) { // rodada par +5 de dano 
            dano += 5;
        }
        return dano;
    }

    public void receberDano(int dano) {
        int danoFinal = RecebeDano(dano);
        energiaAtual -= danoFinal;
        if (energiaAtual < 0) {
            energiaAtual = 0;
        }
    }

    public void registrarVitoria() {
        vitoria++;
        pontos += 3;
    }

    public void registrarDerrota() {
        derrota++;
    }

    public void registrarEmpate() {
        empate++; 
        pontos++;
    }

    public String verificarSituacao() {
        if (energiaAtual >= 30) {
            return "Disponível";
        } else {
            return "Em recuperação";
        }
    }

    public void ExibirSituacao(){
        System.out.println("Codigo: "+codigo);
        System.out.println("Nome: "+nome);
        System.out.println("Tipo: "+tipoRobo());
        System.out.println("Ataque: "+ataque);
        System.out.println("Defesa: "+defesa);
        System.out.println("Energia atual: "+energiaAtual);
        System.out.println("Situação: " +verificarSituacao());
        System.out.println("Vitorias: "+vitoria);
        System.out.println("Derrotas: "+derrota);
        System.out.println("Pontos: "+pontos);
    }

    public void RecuperaEnergia(int qtdeEnergia){
        int custoPonto = qtdeEnergia / 10;

        this.energiaAtual += qtdeEnergia; 
        this.pontos -= custoPonto; 
    }

    public boolean ExcluirRobo(int codigoExclusao){
      return this.vitoria == 0 && this.derrota == 0; 
    }
}