import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Robo> robos = new ArrayList<>();
    static RoboDAO roboDAO = new RoboDAO();
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int opcao = 0;
        // robôs de demonstração: só são gravados se o código ainda não existir no banco (não duplica nem sobrescreve)
        // roboDAO.inserirSeNaoExistir(new RoboOfensivo(1, "Flamengo", 20, 5)); // tem que declarar o "tipo"
        // roboDAO.inserirSeNaoExistir(new RoboEquilibrado(2, "Fluminense", 10, 10));
        // roboDAO.inserirSeNaoExistir(new RoboDefensivo(3, "Cruzeiro", 12, 8));
        // roboDAO.inserirSeNaoExistir(new RoboEquilibrado(4, "Internacional", 19, 2));
        // roboDAO.inserirSeNaoExistir(new RoboOfensivo(5, "Palmeiras", 22, 9));

        do{
            System.out.println("\n===== CAMPEONATO DE ROBOS =====");
            System.out.println("1 - Cadastrar Robo");
            System.out.println("2 - Consultar Robo");
            System.out.println("3 - Listar Robos");
            System.out.println("4 - Realizar Combate");
            System.out.println("5 - Recuperar energia do robô");
            System.out.println("6 - Excluir robô");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();
            try {
            switch (opcao) {
                case 1:
                    System.out.println("\n===== CADASTRAR ROBO =====");

                    System.out.println("Código do robo: ");
                    int codigo = scanner.nextInt();

                    boolean codigoExiste = true;

                    while (codigo <= 0 || codigoExiste) { 
                        if (codigo <= 0) {
                            System.out.println("O código deve ser positivo.");
                        } 
                        else {
                            codigoExiste = roboDAO.existe(codigo); // verifica no banco se o código já existe
                            if (codigoExiste) {
                                System.out.println("O código já existe.");
                            }
                        }
                        if (codigo <= 0 || codigoExiste) {
                            System.out.println("Digite outro código: ");
                            codigo = scanner.nextInt();
                        }
                    }

                    System.out.println("Nome do Robo: ");
                    String nome = scanner.next();

                    System.out.print("Valor de ataque: ");
                    int ataque = scanner.nextInt();

                    if(ataque < 0 || ataque > 30){
                        System.out.println("O ataque deve ser entre 10 e 30");
                        System.out.println("Valor de ataque: ");
                        ataque = scanner.nextInt();
                    }

                    System.out.print("Valor de defesa: ");
                    int defesa = scanner.nextInt();

                    if(defesa < 0 || defesa > 20){
                        System.out.println("A defesa deve ser entre 0 e 20");
                        System.out.println("Valor de defesa: ");
                        defesa = scanner.nextInt();
                    }

                    System.out.println("Tipo do robô: 1 - Ofensivo | 2 - Defensivo | 3 - Equilibrado");
                      int tipo = scanner.nextInt();
                        while (tipo < 1 || tipo > 3) {
                            System.out.println("Tipo inválido. Digite 1, 2 ou 3: ");
                            tipo = scanner.nextInt();
                        }
                        Robo novoRobo;
                        if (tipo == 1) {
                            novoRobo = new RoboOfensivo(codigo, nome, ataque, defesa);
                        } else if (tipo == 2) {
                            novoRobo = new RoboDefensivo(codigo, nome, ataque, defesa);
                        } else {
                            novoRobo = new RoboEquilibrado(codigo, nome, ataque, defesa);
                        }
                        roboDAO.inserir(novoRobo); // se a gravação falhar, cai no catch e a mensagem de sucesso não aparece
                        System.out.println("Robo cadastrado com sucesso!");
                        break;

                    case 2:
                    System.out.println("\n===== CONSULTAR ROBO =====");
                    System.out.println("Digite o código do robo que deseja buscar: ");
                    int buscaCodigo = scanner.nextInt();
                    
                    Robo roboConsulta = roboDAO.buscar(buscaCodigo);

                    if (roboConsulta != null) {
                        System.out.println("\n===========================");
                        roboConsulta.ExibirSituacao();
                        System.out.println("\n===========================");
                    } else {
                        System.out.println("Robô não encontrado.");
                    }
                    break;

                    case 3:
                    System.out.println("\n==== EXIBIR ROBOS ====");
                    robos = roboDAO.listar(); // lista vinda do banco
                    for (Robo robo : robos) {
                        robo.ExibirSituacao();
                    System.out.println("\n===========================");
                    }
                    break;

                    case 4: 
                    System.out.println("\n==== COMBATE DE ROBOS ====");
                    Robo robo1 = solicitarRobo(scanner, null);
                    Robo robo2 = solicitarRobo(scanner, robo1);

                    Robo primeiro;
                    Robo segundo;
                    if (robo1.getPontos() == robo2.getPontos()) {
                        primeiro = robo1.getCodigo() > robo2.getCodigo() ? robo2 : robo1;
                        segundo = robo1.getCodigo() > robo2.getCodigo() ? robo1 : robo2;
                    } else if (robo1.getPontos() < robo2.getPontos()) {
                        primeiro = robo1;
                        segundo = robo2;
                    } else {
                        primeiro = robo2;
                        segundo = robo1;
                    }
                    
                    for (int i = 1; i <= 5; i++) {
                        System.out.println("Rodada " + i + "ª: ");
                        // int dano = primeiro.getAtaque() - segundo.getDefesa();
                        // if (dano < 0) {
                        //     dano = 0;
                        // } else if (dano < 5) {
                        //     dano = 5;
                        // }

                        // if (i % 2 == 0) {
                        //     dano += 5;
                        // }

                        // usa o polimorfismo - cada tipo de robô usa seu comportamento
                        int dano = primeiro.calcularDano(segundo, i);
                        segundo.receberDano(dano);
                        if (segundo.getEnergiaAtual() == 0) {
                        break;
                        }
                        primeiro.ExibirSituacao();
                        System.out.println("\n===========================");
                        segundo.ExibirSituacao();

                        Robo swap = primeiro;
                        primeiro = segundo;
                        segundo = swap;

                        System.out.println("=============================");
                    }

                    if (primeiro.getEnergiaAtual() == segundo.getEnergiaAtual()) {
                        primeiro.registrarEmpate();
                        segundo.registrarEmpate();
                    } else if (primeiro.getEnergiaAtual() > segundo.getEnergiaAtual()) {
                        primeiro.registrarVitoria();
                        segundo.registrarDerrota();
                    } else {
                        segundo.registrarVitoria();
                        primeiro.registrarDerrota();
                    }

                    // grava os dois robôs na mesma transação
                    try {
                        roboDAO.atualizarCombate(robo1, robo2);
                        System.out.println("Combate registrado com sucesso!");
                    } catch (Exception e) {
                        System.out.println("Erro ao gravar o combate: " + e.getMessage() + ". Nenhuma alteração foi salva.");
                        robos = roboDAO.listar(); // descarta os objetos alterados e recarrega do banco
                    }
                    
                    break;

                    case 5:
                        System.out.println("\n==== RECUPERAR ENERGIA DO ROBO ====");
                        System.out.println("Digite o código do robo que deseja recuperar energia: ");
                        int codigoEnergia = scanner.nextInt();

                        Robo roboEnergia = buscarRobo(codigoEnergia);

                        if (roboEnergia == null) {
                            System.out.println("Robô não encontrado.");
                        } else {
                            System.out.println("Digite quanto de energia deseja recuperar do robo: ");
                            int qtdeEnergia = scanner.nextInt();

                            if (qtdeEnergia <= 0) {
                                System.out.println("A quantidade deve ser positiva!");
                            } else if (qtdeEnergia % 10 != 0) {
                                System.out.println("A quantidade deve ser múltipla de 10!");
                            } else {
                                int custoPonto = qtdeEnergia / 10;
                                if(roboEnergia.getPontos() < custoPonto){
                                    System.out.println("Deu Erro: Pontos Insuficientes.");
                                }else if(roboEnergia.getEnergiaAtual() + qtdeEnergia > 100){
                                    System.out.println("O Robo não poderá ter mais que 100 de energia. ");
                                }else{
                                    roboEnergia.RecuperaEnergia(qtdeEnergia);
                                    try {
                                        roboDAO.atualizar(roboEnergia);
                                        System.out.println("A nova quantidade de energia do robo é de: "+roboEnergia.getEnergiaAtual());
                                    } catch (Exception e) {
                                        System.out.println("Erro ao gravar a recuperação: " + e.getMessage() + ". Nenhuma alteração foi salva.");
                                        robos = roboDAO.listar(); // descarta o objeto alterado e recarrega do banco
                                    }
                                }                           
                            }
                        }
               
                    break;

                    case 6: 
                        System.out.println("\n ==== EXCLUIR ROBO ===");
                        System.out.println("Digite o código do robo que deseja exluir: ");
                        int codigoExclusao = scanner.nextInt();

                        Robo roboExcluir = buscarRobo(codigoExclusao);

                        if(roboExcluir == null){
                            System.out.println("Robô não encontrado.");
                        }else if(roboExcluir.getVitoria() > 0 || roboExcluir.getDerrota() > 0){
                            System.out.println("O robo não pode ser excluido pois ja participou de uma batalha. ");
                        }else{
                            if (roboDAO.excluir(codigoExclusao)) {
                                System.out.println("O Robo foi excluido com sucesso! ");
                            } else {
                                System.out.println("Não foi possível excluir o robô.");
                            }
                        }

                    break;

                    case 0: 
                    System.out.println("Programa encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }
            } catch (java.util.InputMismatchException e) {
                throw e;
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 0);
        scanner.close();
    }

    static Robo solicitarRobo(Scanner scanner, Robo repetidoRobo) throws Exception {
        Robo robo;
        int codigoBatalha = 0;
        do {
            System.out.println("Digite o código do robo: ");
            codigoBatalha = scanner.nextInt();
            robo = buscarRobo(codigoBatalha);
            if (robo == null) {
                System.out.println("Robo não encontrado! Digite novamente.");
            } else if(repetidoRobo != null && robo.getCodigo() == repetidoRobo.getCodigo()){ // p não repetir o robo
                System.out.println("Este robo já foi selecionado. Tente novamente");
                robo = null;
            }
        } while (robo == null);

        return robo;
    }

    static Robo buscarRobo(int codigo) throws Exception {
        return roboDAO.buscar(codigo); // busca no banco e já devolve a subclasse correta
    }
}
