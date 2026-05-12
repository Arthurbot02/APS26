package aps2;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.JTextField;

public class TelaCadastro extends JFrame {

    private JComboBox<String> boxCidade;
    private JComboBox<String> boxDoenca;
    private JTextField fieldData;
    private JTextField fieldQuantidade;
    private JTextField fieldObservacao;

    public TelaCadastro() {
        montarTela();
        carregarCombos();
        setLocationRelativeTo(null);
    }

    // Monta a tela inicial de cadastro.
    private void montarTela() {
        setTitle("Cadastro de Casos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(680, 500);

        JLabel titulo = new JLabel("Cadastro de Casos");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setHorizontalAlignment(JLabel.CENTER);

        boxCidade = new JComboBox<>();
        boxDoenca = new JComboBox<>();
        fieldData = new JTextField();
        fieldQuantidade = new JTextField();
        fieldObservacao = new JTextField();

        JPanel painelCampos = new JPanel(new GridLayout(5, 2, 12, 12));
        painelCampos.add(new JLabel("Cidade:"));
        painelCampos.add(boxCidade);
        painelCampos.add(new JLabel("Doenca:"));
        painelCampos.add(boxDoenca);
        painelCampos.add(new JLabel("Data:"));
        painelCampos.add(fieldData);
        painelCampos.add(new JLabel("Quantidade:"));
        painelCampos.add(fieldQuantidade);
        painelCampos.add(new JLabel("Observacoes:"));
        painelCampos.add(fieldObservacao);

        JButton botaoCadastrar = new JButton("Cadastrar");
        JButton botaoLimpar = new JButton("Limpar");
        JButton botaoAnalise = new JButton("Analise e Comparacao");

        botaoCadastrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                cadastrar();
            }
        });

        botaoLimpar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                limparCampos();
            }
        });

        botaoAnalise.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                trocarJanela();
            }
        });

        JPanel painelBotoes = new JPanel();
        painelBotoes.add(botaoCadastrar);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoAnalise);

        JPanel painelCentro = new JPanel(new BorderLayout(10, 10));
        painelCentro.add(new JLabel("Dados do Registro"), BorderLayout.NORTH);
        painelCentro.add(painelCampos, BorderLayout.CENTER);
        painelCentro.add(new JSeparator(), BorderLayout.SOUTH);

        JPanel painelPrincipal = new JPanel(new BorderLayout(20, 20));
        painelPrincipal.setBorder(javax.swing.BorderFactory.createEmptyBorder(25, 50, 25, 50));
        painelPrincipal.add(titulo, BorderLayout.NORTH);
        painelPrincipal.add(painelCentro, BorderLayout.CENTER);
        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);

        add(painelPrincipal);
    }

    // Preenche os combos de cidade e doenca com dados do banco.
    private void carregarCombos() {
        carregarCidades();
        carregarDoencas();
    }

    private void carregarCidades() {
        String sql = "SELECT nome FROM cidade ORDER BY nome";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = Conexaobd.conectar();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            boxCidade.removeAllItems();

            while (rs.next()) {
                boxCidade.addItem(rs.getString("nome"));
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar cidades: " + e.getMessage());
        } finally {
            fechar(rs, stmt, conn);
        }
    }

    private void carregarDoencas() {
        String sql = "SELECT nome FROM doenca ORDER BY nome";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = Conexaobd.conectar();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            boxDoenca.removeAllItems();

            while (rs.next()) {
                boxDoenca.addItem(rs.getString("nome"));
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar doencas: " + e.getMessage());
        } finally {
            fechar(rs, stmt, conn);
        }
    }

    // Pega os dados da tela e chama o DAO para salvar no banco.
    private void cadastrar() {
        if (boxCidade.getSelectedItem() == null || boxDoenca.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Selecione cidade e doenca.");
            return;
        }

        String cidade = boxCidade.getSelectedItem().toString();
        String doenca = boxDoenca.getSelectedItem().toString();
        String data = formatarData(fieldData.getText().trim());
        String quantidadeTexto = fieldQuantidade.getText().trim();

        if (data.isEmpty() || quantidadeTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe data e quantidade.");
            return;
        }

        try {
            int quantidade = Integer.parseInt(quantidadeTexto);

            CasoDAO dao = new CasoDAO();
            dao.cadastrarCaso(cidade, doenca, data, quantidade);

            JOptionPane.showMessageDialog(this, "Caso cadastrado com sucesso.");
            limparCampos();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Quantidade precisa ser um numero.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // Aceita data em yyyy-mm-dd ou dd/mm/yyyy e converte para o formato do MySQL.
    private String formatarData(String data) {
        if (data.contains("/")) {
            String dia = data.substring(0, 2);
            String mes = data.substring(3, 5);
            String ano = data.substring(6, 10);
            return ano + "-" + mes + "-" + dia;
        }

        return data;
    }

    // Fecha objetos do banco. Foi feito assim para usar try/catch simples, como nas aulas.
    private void fechar(ResultSet rs, PreparedStatement stmt, Connection conn) {
        try {
            if (rs != null) {
                rs.close();
            }
            if (stmt != null) {
                stmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao fechar conexao: " + e.getMessage());
        }
    }

    // Limpa os campos digitados pelo usuario.
    private void limparCampos() {
        fieldData.setText("");
        fieldQuantidade.setText("");
        fieldObservacao.setText("");
        boxCidade.setSelectedIndex(0);
        boxDoenca.setSelectedIndex(0);
    }

    // Fecha a tela de cadastro e abre a tela de analise.
    private void trocarJanela() {
        TelaAnalise tela = new TelaAnalise();
        tela.setVisible(true);
        dispose();
    }
}
