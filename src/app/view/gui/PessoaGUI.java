package app.view.gui;

import app.controller.SistemaController;
import app.model.Pessoa;
import app.util.ArquivoUtil;

import javax.swing.*;
import java.awt.*;
import java.util.regex.Pattern;

public class PessoaGUI extends JFrame {
    private SistemaController controller;
    private final SistemaAchadosPerdidosGUI parent;
    private JTextField nomeField;
    private JTextField telefoneField;
    private JTextField documentoField;
    private JTextArea outputArea;

    // CONSTRUTOR RECEBE CONTROLLEr (MVC)
    public PessoaGUI(SistemaController controller, SistemaAchadosPerdidosGUI parent) {
        this.controller = controller;
        this.parent = parent;

        setTitle("Cadastro de Pessoa - Achados e Perdidos");
        setSize(900, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(parent);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Nome:"), gbc);
        gbc.gridx = 1;
        nomeField = new JTextField(20);
        add(nomeField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Telefone:"), gbc);
        gbc.gridx = 1;
        telefoneField = new JTextField(15);
        // Dica para o usuário
        telefoneField.setToolTipText("Apenas números. Ex: 11999999999 ou 9999-9999");
        add(telefoneField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Documento:"), gbc);
        gbc.gridx = 1;
        documentoField = new JTextField(15);
        // Dica para o usuário
        documentoField.setToolTipText("CPF com 11 dígitos. Ex: 12345678901");
        add(documentoField, gbc);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        JButton cadastrarBtn = new JButton("Cadastrar");
        JButton limparBtn = new JButton("Limpar");
        JButton voltarBtn = new JButton("Voltar");
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;

        botoes.add(voltarBtn);
        botoes.add(cadastrarBtn);
        botoes.add(limparBtn);
        add(botoes, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        outputArea = new JTextArea(8, 35);
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), gbc);

        voltarBtn.addActionListener(e -> {
            dispose();
            parent.setVisible(true);
        });

        cadastrarBtn.addActionListener(e -> cadastrarPessoa());
        limparBtn.addActionListener(e -> limparCampos());
    }

    // =========================================================================
    // NOVOS MÉTODOS PARA VALIDAÇÃO DE DADOS
    // =========================================================================

    // valida se telefone contém apenas números e tem formato válido
    private boolean validarTelefone(String telefone) {
        // Remove espaços, traços e parênteses
        String telefoneLimpo = telefone.replaceAll("[\\s\\-\\(\\)]", "");
        // Aceita 8 a 11 dígitos (fixo ou celular com DDD)
        return Pattern.matches("\\d{8,11}", telefoneLimpo);
    }

    // valida se documento contém apenas números e tem 11 dígitos
    private boolean validarDocumento(String documento) {
        String docLimpo = documento.replaceAll("[\\s\\.\\-]", "");
        return Pattern.matches("\\d{11}", docLimpo);
    }

    // exceção personalizada para dados inválidos
    private class DadosInvalidosException extends Exception {
        public DadosInvalidosException(String mensagem) {
            super(mensagem);
        }
    }

    // CADASTRO COM VALIDAÇÃO DE DADOS NUMÉRICOS
    private void cadastrarPessoa() {
        try {
            String nome = nomeField.getText().trim();
            String telefone = telefoneField.getText().trim();
            String documento = documentoField.getText().trim();

            // VALIDAÇÃO BÁSICA - campos vazios
            if (nome.isEmpty() || telefone.isEmpty() || documento.isEmpty()) {
                throw new DadosInvalidosException("Todos os campos devem ser preenchidos!");
            }

            // VALIDAÇÃO DE TELEFONE - apenas números
            if (!validarTelefone(telefone)) {
                throw new DadosInvalidosException(
                        "Telefone inválido!\n" +
                                "• Use apenas números\n" +
                                "• Exemplos: 11999999999 ou 9999-9999\n" +
                                "• Mínimo 8 dígitos, máximo 11 dígitos"
                );
            }

            // VALIDAÇÃO DE DOCUMENTO - apenas números e 11 dígitos
            if (!validarDocumento(documento)) {
                throw new DadosInvalidosException(
                        "Documento inválido!\n" +
                                "• Deve conter APENAS números\n" +
                                "• Deve ter EXATAMENTE 11 dígitos\n" +
                                "• Exemplo: 12345678901"
                );
            }

            // FORMATA OS DADOS (remove caracteres não numéricos)
            String telefoneFormatado = telefone.replaceAll("[^\\d]", "");
            String documentoFormatado = documento.replaceAll("[^\\d]", "");

            // CRIAÇÃO DA PESSOA COM DADOS FORMATADOS
            Pessoa p = new Pessoa(nome, telefoneFormatado, documentoFormatado);

            // ADICIONA APENAS VIA CONTROLLER (MVC)
            controller.adicionarPessoa(p);

            // SALVA EM ARQUIVO
            ArquivoUtil.salvar("Nova pessoa: " + p.toString());

            // MOSTRA NA TELA
            outputArea.append("✓ Cadastrado: " + p + "\n---\n");
            limparCampos();

        } catch (DadosInvalidosException e) {
            // TRATAMENTO DE EXCEÇÃO PERSONALIZADA
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Dados Inválidos",
                    JOptionPane.WARNING_MESSAGE);

            // DESTACA O CAMPO COM PROBLEMA
            if (e.getMessage().contains("Telefone")) {
                telefoneField.requestFocus();
                telefoneField.selectAll();
            } else if (e.getMessage().contains("Documento")) {
                documentoField.requestFocus();
                documentoField.selectAll();
            }

        } catch (Exception e) {
            ArquivoUtil.salvar("ERRO no cadastro: " + e.getMessage());
            JOptionPane.showMessageDialog(this,
                    "Erro inesperado no cadastro.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        nomeField.setText("");
        telefoneField.setText("");
        documentoField.setText("");
        nomeField.requestFocus();
    }
}