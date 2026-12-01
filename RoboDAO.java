import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

// Todos os comandos SQL ficam aqui; as regras de combate e validação ficam nas outras classes
public class RoboDAO {

    private static final String COLUNAS = "codigo, nome, ataque, defesa, energia, vitorias, derrotas, empates, pontos, tipo";

    // INCLUSÃO
    public void inserir(Robo robo) throws Exception {
        Connection conn = Conexao.getConnection();
        try (PreparedStatement pstm = conn.prepareStatement(
                "INSERT INTO robo (" + COLUNAS + ") VALUES (?,?,?,?,?,?,?,?,?,?);")) {
            pstm.setInt(1, robo.getCodigo());
            pstm.setString(2, robo.getNome());
            pstm.setInt(3, robo.getAtaque());
            pstm.setInt(4, robo.getDefesa());
            pstm.setInt(5, robo.getEnergiaAtual());
            pstm.setInt(6, robo.getVitoria());
            pstm.setInt(7, robo.getDerrota());
            pstm.setInt(8, robo.getEmpate());
            pstm.setInt(9, robo.getPontos());
            pstm.setString(10, robo.tipoRobo());
            pstm.executeUpdate();
        } finally {
            Conexao.closeConnect();
        }
    }

    // usado para robôs de demonstração: não duplica nem sobrescreve o que já existe
    public boolean inserirSeNaoExistir(Robo robo) throws Exception {
        if (existe(robo.getCodigo())) {
            return false;
        }
        inserir(robo);
        return true;
    }

    // CONSULTA
    public boolean existe(int codigo) throws Exception {
        Connection conn = Conexao.getConnection();
        try (PreparedStatement pstm = conn.prepareStatement("SELECT 1 FROM robo WHERE codigo = ?;")) {
            pstm.setInt(1, codigo);
            try (ResultSet rs = pstm.executeQuery()) {
                return rs.next();
            }
        } finally {
            Conexao.closeConnect();
        }
    }

    public Robo buscar(int codigo) throws Exception {
        Connection conn = Conexao.getConnection();
        try (PreparedStatement pstm = conn.prepareStatement("SELECT " + COLUNAS + " FROM robo WHERE codigo = ?;")) {
            pstm.setInt(1, codigo);
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    return criarRobo(rs);
                }
                return null;
            }
        } finally {
            Conexao.closeConnect();
        }
    }

    public ArrayList<Robo> listar() throws Exception {
        ArrayList<Robo> robos = new ArrayList<>();
        Connection conn = Conexao.getConnection();
        try (PreparedStatement pstm = conn.prepareStatement("SELECT " + COLUNAS + " FROM robo ORDER BY codigo;");
             ResultSet rs = pstm.executeQuery()) {
            while (rs.next()) {
                robos.add(criarRobo(rs));
            }
        } finally {
            Conexao.closeConnect();
        }
        return robos;
    }

    // ATUALIZAÇÃO de um robô (ex: recuperação de energia)
    public void atualizar(Robo robo) throws Exception {
        Connection conn = Conexao.getConnection();
        try {
            conn.setAutoCommit(false);
            try {
                atualizarRobo(conn, robo);
                conn.commit();
            } catch (Exception e) {
                conn.rollback();
                throw e;
            }
        } finally {
            Conexao.closeConnect();
        }
    }

    // ATUALIZAÇÃO dos dois robôs do combate na mesma transação (ou grava os dois ou nenhum)
    public void atualizarCombate(Robo robo1, Robo robo2) throws Exception {
        Connection conn = Conexao.getConnection();
        try {
            conn.setAutoCommit(false);
            try {
                atualizarRobo(conn, robo1);
                atualizarRobo(conn, robo2);
                conn.commit();
            } catch (Exception e) {
                conn.rollback();
                throw e;
            }
        } finally {
            Conexao.closeConnect();
        }
    }

    // EXCLUSÃO
    public boolean excluir(int codigo) throws Exception {
        Connection conn = Conexao.getConnection();
        try (PreparedStatement pstm = conn.prepareStatement("DELETE FROM robo WHERE codigo = ?;")) {
            pstm.setInt(1, codigo);
            return pstm.executeUpdate() == 1;
        } finally {
            Conexao.closeConnect();
        }
    }

    private void atualizarRobo(Connection conn, Robo robo) throws Exception {
        try (PreparedStatement pstm = conn.prepareStatement(
                "UPDATE robo SET energia = ?, vitorias = ?, derrotas = ?, empates = ?, pontos = ? WHERE codigo = ?;")) {
            pstm.setInt(1, robo.getEnergiaAtual());
            pstm.setInt(2, robo.getVitoria());
            pstm.setInt(3, robo.getDerrota());
            pstm.setInt(4, robo.getEmpate());
            pstm.setInt(5, robo.getPontos());
            pstm.setInt(6, robo.getCodigo());
            if (pstm.executeUpdate() != 1) {
                throw new Exception("Robô " + robo.getCodigo() + " não encontrado para atualização");
            }
        }
    }

    // usa o tipo gravado para criar a subclasse correta, com todo o estado salvo
    private Robo criarRobo(ResultSet rs) throws Exception {
        int codigo = rs.getInt("codigo");
        String nome = rs.getString("nome");
        int ataque = rs.getInt("ataque");
        int defesa = rs.getInt("defesa");
        int energia = rs.getInt("energia");
        int vitorias = rs.getInt("vitorias");
        int derrotas = rs.getInt("derrotas");
        int empates = rs.getInt("empates");
        int pontos = rs.getInt("pontos");
        String tipo = rs.getString("tipo");

        if (tipo.equals("Ofensivo")) {
            return new RoboOfensivo(codigo, nome, ataque, defesa, energia, vitorias, derrotas, empates, pontos);
        } else if (tipo.equals("Defensivo")) {
            return new RoboDefensivo(codigo, nome, ataque, defesa, energia, vitorias, derrotas, empates, pontos);
        } else if (tipo.equals("Equilibrado")) {
            return new RoboEquilibrado(codigo, nome, ataque, defesa, energia, vitorias, derrotas, empates, pontos);
        }
        throw new Exception("Tipo de robô inválido no banco: " + tipo);
    }
}
