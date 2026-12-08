import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
public class RoboDAO {
    public boolean cadastrar(Robo robo) throws Exception {

    String sql = """
        INSERT INTO robo (
            codigo, nome, ataque, defesa, energia,
            vitorias, derrotas, empates, pontos,
            combates, tipo
        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
    """;

    try (Connection conn = Conexao.getConnection();
    
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, robo.codigo());
        stmt.setString(2, robo.nome());
        stmt.setInt(3, robo.ataqueBase());
        stmt.setInt(4, robo.defesaBase());
        stmt.setInt(5, robo.energia());
        stmt.setInt(6, robo.win());
        stmt.setInt(7, robo.lose());
        stmt.setInt(8, robo.empate());
        stmt.setInt(9, robo.ponto());
        stmt.setInt(10, robo.combate());
        stmt.setString(11, robo.tipoBanco());

        return stmt.executeUpdate() == 1;

    } catch (SQLException e) {

        System.out.println("Erro ao cadastrar robô: " + e.getMessage());

        return false;
    }
}

public ArrayList<Robo> listarTodos() throws Exception {

    ArrayList<Robo> lista = new ArrayList<>();

    String sql = "SELECT * FROM robo";

    try (Connection conn = Conexao.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {

            int codigo = rs.getInt("codigo");
            String nome = rs.getString("nome");
            int ataque = rs.getInt("ataque");
            int defesa = rs.getInt("defesa");
            int energia = rs.getInt("energia");

            int vitorias = rs.getInt("vitorias");
            int derrotas = rs.getInt("derrotas");
            int empates = rs.getInt("empates");
            int combates = rs.getInt("combates");
            int pontos = rs.getInt("pontos");

            String tipo = rs.getString("tipo");

            Robo robo = null;

            switch (tipo) {

                case "Ofensivo":
                    robo = new RoboOfensivo(
                        codigo, nome, ataque, defesa,
                        energia, vitorias, derrotas,
                        empates, combates, pontos
                    );
                    break;

                case "Defensivo":
                    robo = new RoboDefensivo(
                        codigo, nome, ataque, defesa,
                        energia, vitorias, derrotas,
                        empates, combates, pontos
                    );
                    break;

                case "Equilibrado":
                    robo = new RoboEquilibrado(
                        codigo, nome, ataque, defesa,
                        energia, vitorias, derrotas,
                        empates, combates, pontos
                    );
                    break;
            }

            if (robo != null) {
                lista.add(robo);
            }
        }
    }

    return lista;
}
public boolean excluir(int codigo) {

    String sql = "DELETE FROM robo WHERE codigo = ?";

    try (Connection conn = Conexao.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, codigo);

        return stmt.executeUpdate() == 1;

    } catch (Exception e) {

        System.out.println("Erro ao excluir robô: " + e.getMessage());

        return false;
    }
}
public boolean atualizar(Robo robo) {

    String sql = """
        UPDATE robo SET
            nome = ?,
            ataque = ?,
            defesa = ?,
            energia = ?,
            vitorias = ?,
            derrotas = ?,
            empates = ?,
            pontos = ?,
            combates = ?
        WHERE codigo = ?
    """;

    try (Connection conn = Conexao.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, robo.nome());
        stmt.setInt(2, robo.ataqueBase());
        stmt.setInt(3, robo.defesaBase());
        stmt.setInt(4, robo.energia());
        stmt.setInt(5, robo.win());
        stmt.setInt(6, robo.lose());
        stmt.setInt(7, robo.empate());
        stmt.setInt(8, robo.ponto());
        stmt.setInt(9, robo.combate());
        stmt.setInt(10, robo.codigo());

        return stmt.executeUpdate() == 1;

    } catch (Exception e) {

        System.out.println("Erro ao atualizar robô: " + e.getMessage());
        return false;
    }
}

private void preencherAtualizacao(
        PreparedStatement stmt, Robo robo
) throws SQLException {

    stmt.setInt(1, robo.energia());
    stmt.setInt(2, robo.win());
    stmt.setInt(3, robo.lose());
    stmt.setInt(4, robo.empate());
    stmt.setInt(5, robo.ponto());
    stmt.setInt(6, robo.combate());
    stmt.setInt(7, robo.codigo());
}

public boolean atualizarCombate(Robo robo1, Robo robo2) {

    String sql = """
        UPDATE robo SET
            energia = ?,
            vitorias = ?,
            derrotas = ?,
            empates = ?,
            pontos = ?,
            combates = ?
        WHERE codigo = ?
    """;

    try (Connection conn = Conexao.getConnection()) {

        conn.setAutoCommit(false);

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Atualiza o primeiro robô
            preencherAtualizacao(stmt, robo1);
            int resultado1 = stmt.executeUpdate();

            if (resultado1 != 1) {
                throw new SQLException("Falha ao atualizar o primeiro robô.");
            }

            // Atualiza o segundo robô
            preencherAtualizacao(stmt, robo2);
            int resultado2 = stmt.executeUpdate();

            if (resultado2 != 1) {
                throw new SQLException("Falha ao atualizar o segundo robô.");
            }

            // Confirma as duas atualizações
            conn.commit();

            return true;

        } catch (Exception e) {

            // Desfaz as duas atualizações
            conn.rollback();

            System.out.println("Combate não foi salvo: " + e.getMessage());

            return false;
        }

    } catch (Exception e) {

        System.out.println("Erro na transação: " + e.getMessage());

        return false;
    }
}
    
}
