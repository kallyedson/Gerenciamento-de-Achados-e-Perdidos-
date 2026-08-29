package app.view.gui;

import app.controller.SistemaController;
import app.model.ObjetoPerdido;

import javax.swing.*;
import java.awt.*;

public class ObjetoPerdidoGUI extends JFrame {
    private JTextField descricaoField;
    private JTextField categoriaField;
    private JTextField localEncontradoField;
    private JTextArea outputArea;

    // CONTROLLER DO MVC
    private SistemaController controller;
    private SistemaAchadosPerdidosGUI parent;

    // CONSTRUTOR RECEBE CONTROLLER
    public ObjetoPerdidoGUI(SistemaController controller, SistemaAchadosPerdidosGUI parent) {
        this.controller = controller;
        this.parent = parent;

        setTitle("Cadastro de Objetos Perdidos");
        setSize(900, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(parent);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Descrição:"), gbc);
        gbc.gridx = 1;
        descricaoField = new JTextField(20);
        add(descricaoField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Categoria:"), gbc);
        gbc.gridx = 1;
        categoriaField = new JTextField(20);
        add(categoriaField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Local encontrado:"), gbc);
        gbc.gridx = 1;
        localEncontradoField = new JTextField(20);
        add(localEncontradoField, gbc);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        JButton cadastrarBtn = new JButton("Cadastrar");
        JButton limparBtn = new JButton("Limpar");
        JButton voltarBtn = new JButton("Voltar");
        botoes.add(voltarBtn);
        botoes.add(cadastrarBtn);
        botoes.add(limparBtn);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(botoes, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        outputArea = new JTextArea(8, 35);
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), gbc);

        voltarBtn.addActionListener(e -> {
            dispose();
            parent.setVisible(true);
        });
        cadastrarBtn.addActionListener(e -> cadastrarObjeto());
        limparBtn.addActionListener(e -> limparCampos());
    }

    // CADASTRAR OBJETO
    private void cadastrarObjeto() {
        try {
            String descricao = descricaoField.getText().trim();
            String categoria = categoriaField.getText().trim();
            String localEncontrado = localEncontradoField.getText().trim();

            if (descricao.isEmpty() || categoria.isEmpty() || localEncontrado.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos.");
                return;
            }

            ObjetoPerdido obj = new ObjetoPerdido(descricao, categoria, localEncontrado);

            // ADICIONA VIA CONTROLLER (MVC)
            controller.adicionarObjeto(obj);

            outputArea.append("✓ Objeto cadastrado: " + obj + "\n---\n");
            limparCampos();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar objeto: " + e.getMessage());
        }
    }

    // LIMPAR CAMPOS
    private void limparCampos() {
        descricaoField.setText("");
        categoriaField.setText("");
        localEncontradoField.setText("");
        descricaoField.requestFocus();
    }
}