package com.biblioteca.dao;

import com.biblioteca.Conexao;

import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BibliotecaDAO {

    // =====================================================
    // 📚 LIVROS
    // =====================================================

    public void cadastrarLivro(String titulo, String autor, int ano, int categoria, int qtd) {

        String sql = """
        INSERT INTO livros (titulo, autor, ano_publicacao, id_categoria, quantidade_total)
        VALUES (?, ?, ?, ?, ?)
    """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, titulo);
            ps.setString(2, autor);
            ps.setInt(3, ano);
            ps.setInt(4, categoria);
            ps.setInt(5, qtd);

            ps.executeUpdate();

            System.out.println("Livro cadastrado!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 📌 LISTAR LIVROS COM CATEGORIA (JOIN)
    public void listarLivros() {

        String sql = """
        SELECT l.id_livro, l.titulo, l.autor,
               c.nome_categoria,
               l.quantidade_total,
               l.quantidade_emprestada
        FROM livros l
        JOIN categorias c ON c.id_categoria = l.id_categoria
    """;

        try (Connection conn = Conexao.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id_livro") + " - " +
                                rs.getString("titulo") +
                                " | " +
                                rs.getString("nome_categoria")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void excluirLivro(int id) {

        String sql = "DELETE FROM livros WHERE id_livro = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Livro excluído!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =====================================================
    // 👤 LEITORES (CRUD COMPLETO)
    // =====================================================

    public void cadastrarLeitor(String nome, String cpf, String email, String tel) {

        String sql = """
            INSERT INTO leitores (nome, cpf, email, telefone)
            VALUES (?, ?, ?, ?)
        """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nome);
            ps.setString(2, cpf);
            ps.setString(3, email);
            ps.setString(4, tel);

            ps.executeUpdate();
            System.out.println("Leitor cadastrado!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void listarLeitores() {

        String sql = "SELECT * FROM leitores";

        try (Connection conn = Conexao.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id_leitor") + " - " +
                                rs.getString("nome") +
                                " | CPF: " + rs.getString("cpf")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void buscarLeitorPorId(int id) {

        String sql = "SELECT * FROM leitores WHERE id_leitor = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(rs.getString("nome") + " - " + rs.getString("cpf"));
            } else {
                System.out.println("Leitor não encontrado!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void atualizarLeitor(int id, String nome, String email, String tel) {

        String sql = """
            UPDATE leitores
            SET nome = ?, email = ?, telefone = ?
            WHERE id_leitor = ?
        """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nome);
            ps.setString(2, email);
            ps.setString(3, tel);
            ps.setInt(4, id);

            ps.executeUpdate();
            System.out.println("Leitor atualizado!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void excluirLeitor(int id) {

        String sql = "DELETE FROM leitores WHERE id_leitor = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Leitor excluído!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =====================================================
    // 📖 EMPRÉSTIMO
    // =====================================================

    public void emprestarLivro(int idLivro, int idLeitor, LocalDate devolucaoPrevista) {

        try (Connection conn = Conexao.conectar()) {

            // verifica estoque
            String check = """
                SELECT quantidade_total, quantidade_emprestada
                FROM livros
                WHERE id_livro = ?
            """;

            PreparedStatement ps = conn.prepareStatement(check);
            ps.setInt(1, idLivro);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                if (rs.getInt("quantidade_emprestada") >= rs.getInt("quantidade_total")) {
                    System.out.println("Livro indisponível!");
                    return;
                }
            }

            // insere empréstimo
            String sql = """
                INSERT INTO emprestimos
                (id_livro, id_leitor, data_devolucao_prevista)
                VALUES (?, ?, ?)
            """;

            PreparedStatement ps2 = conn.prepareStatement(sql);
            ps2.setInt(1, idLivro);
            ps2.setInt(2, idLeitor);
            ps2.setDate(3, Date.valueOf(devolucaoPrevista));
            ps2.executeUpdate();

            // atualiza estoque
            String upd = """
                UPDATE livros
                SET quantidade_emprestada = quantidade_emprestada + 1
                WHERE id_livro = ?
            """;

            PreparedStatement ps3 = conn.prepareStatement(upd);
            ps3.setInt(1, idLivro);
            ps3.executeUpdate();

            System.out.println("Empréstimo realizado!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =====================================================
    // 📦 DEVOLUÇÃO + MULTA
    // =====================================================

    public void devolverLivro(int idEmprestimo) {

        try (Connection conn = Conexao.conectar()) {

            String sql = """
                SELECT id_livro, data_devolucao_prevista
                FROM emprestimos
                WHERE id_emprestimo = ?
            """;

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idEmprestimo);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Empréstimo não encontrado!");
                return;
            }

            int idLivro = rs.getInt("id_livro");
            LocalDate prevista = rs.getDate("data_devolucao_prevista").toLocalDate();
            LocalDate hoje = LocalDate.now();

            long atraso = ChronoUnit.DAYS.between(prevista, hoje);

            double multa = 0;

            if (atraso > 0) {
                multa = atraso * 2.0; // R$2 por dia
            }

            // atualiza devolução
            String updEmp = """
                UPDATE emprestimos
                SET data_devolucao_real = ?, valor_multa = ?
                WHERE id_emprestimo = ?
            """;

            PreparedStatement ps2 = conn.prepareStatement(updEmp);
            ps2.setDate(1, Date.valueOf(hoje));
            ps2.setDouble(2, multa);
            ps2.setInt(3, idEmprestimo);
            ps2.executeUpdate();

            // devolve estoque
            String updLivro = """
                UPDATE livros
                SET quantidade_emprestada = quantidade_emprestada - 1
                WHERE id_livro = ?
            """;

            PreparedStatement ps3 = conn.prepareStatement(updLivro);
            ps3.setInt(1, idLivro);
            ps3.executeUpdate();

            System.out.println("Livro devolvido!");
            System.out.println("Multa: R$ " + multa);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =====================================================
    // 📊 RELATÓRIOS
    // =====================================================

    public void livrosEmprestados() {

        String sql = """
            SELECT l.titulo, le.nome, e.data_emprestimo
            FROM emprestimos e
            JOIN livros l ON l.id_livro = e.id_livro
            JOIN leitores le ON le.id_leitor = e.id_leitor
            WHERE e.data_devolucao_real IS NULL
        """;

        try (Connection conn = Conexao.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getString("titulo") +
                                " -> " +
                                rs.getString("nome")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void historicoEmprestimos() {

        String sql = """
            SELECT e.id_emprestimo, l.titulo, le.nome,
                   e.data_emprestimo,
                   e.data_devolucao_real,
                   e.valor_multa
            FROM emprestimos e
            JOIN livros l ON l.id_livro = e.id_livro
            JOIN leitores le ON le.id_leitor = e.id_leitor
            ORDER BY e.id_emprestimo DESC
        """;

        try (Connection conn = Conexao.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id_emprestimo") +
                                " | " + rs.getString("titulo") +
                                " | " + rs.getString("nome") +
                                " | multa: R$ " + rs.getDouble("valor_multa")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void listarCategorias() {

        String sql = "SELECT id_categoria, nome_categoria FROM categorias ORDER BY id_categoria";

        try (Connection conn = Conexao.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n===== CATEGORIAS =====");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id_categoria") +
                                " - " +
                                rs.getString("nome_categoria")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}