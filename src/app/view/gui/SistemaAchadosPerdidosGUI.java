package app.view.gui;

import app.controller.SistemaController;
import app.model.ObjetoPerdido;
import app.model.Pessoa;
import app.model.RegistroAchado;
import app.util.ArquivoUtil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SistemaAchadosPerdidosGUI extends JFrame {
    // CONTROLLER ÚNICO - MVC
    private SistemaController controller = new SistemaController();

    public SistemaAchadosPerdidosGUI() {
        setTitle("Sistema Geral de Gerenciamento de Achados e Perdidos - v2.0");
        setSize(900, 450);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // PARA TRATAR O FECHAMENTO

        // CARREGAR DADOS AO INICIAR
        controller.carregarDados();

        // LISTENER PARA SALVAR AO FECHAR
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int confirm = JOptionPane.showConfirmDialog(
                        SistemaAchadosPerdidosGUI.this,
                        "Deseja salvar todos os dados antes de sair?",
                        "Confirmar Saída",
                        JOptionPane.YES_NO_CANCEL_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    controller.salvarDados();
                    JOptionPane.showMessageDialog(SistemaAchadosPerdidosGUI.this,
                            "Dados salvos com sucesso!");
                    System.exit(0);
                } else if (confirm == JOptionPane.NO_OPTION) {
                    System.exit(0);
                }
            }
        });

        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 3, 10, 10));

        JButton cadPessoaBtn = new JButton("Cadastrar Pessoas");
        JButton cadObjetoBtn = new JButton("Cadastrar Objetos Perdidos");
        JButton registrosBtn = new JButton("Registrar Objetos Encontrados");
        JButton sairBtn = new JButton("Sair");
        JButton listarPessoasBtn = new JButton("Listar Pessoas");
        JButton listarObjetosBtn = new JButton("Listar Objetos Perdidos");
        JButton listarRegistrosBtn = new JButton("Listar Registros de Achados");
        JButton imprimirBtn = new JButton("Imprimir Relatório");
        JButton salvarBtn = new JButton("Salvar Dados"); // NOVO BOTÃO

        JPanel painelCadastro = new JPanel(new GridLayout(3, 1, 5, 5));
        painelCadastro.setBorder(BorderFactory.createTitledBorder("Cadastros"));
        painelCadastro.add(cadPessoaBtn);
        painelCadastro.add(cadObjetoBtn);
        painelCadastro.add(registrosBtn);

        JPanel painelListagem = new JPanel(new GridLayout(3, 1, 5, 5));
        painelListagem.setBorder(BorderFactory.createTitledBorder("Listagem"));
        painelListagem.add(listarPessoasBtn);
        painelListagem.add(listarObjetosBtn);
        painelListagem.add(listarRegistrosBtn);

        JPanel painelSistema = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painelSistema.setBorder(BorderFactory.createTitledBorder("Sistema"));
        painelSistema.add(sairBtn);
        painelSistema.add(imprimirBtn);
        painelSistema.add(salvarBtn);

        add(painelCadastro);
        add(painelListagem);
        add(painelSistema);

        // AÇÕES DOS BOTÕES
        listarPessoasBtn.addActionListener(e -> {
            JFrame frame = new JFrame("Lista de Pessoas");
            frame.setSize(450, 450);
            frame.setLocationRelativeTo(this);
            JTextArea textArea = new JTextArea();
            textArea.setEditable(false);

            if (controller.getListaPessoas().isEmpty()) {
                textArea.setText("Nenhuma pessoa cadastrada.");
            } else {
                StringBuilder sb = new StringBuilder();
                for (Pessoa p : controller.getListaPessoas()) {
                    sb.append(p).append("\n---\n");
                }
                textArea.setText(sb.toString());
            }
            JScrollPane scrollPane = new JScrollPane(textArea);
            frame.add(scrollPane);
            frame.setVisible(true);
        });

        listarObjetosBtn.addActionListener(e -> {
            JFrame frame = new JFrame("Lista de Objetos");
            frame.setSize(450, 450);
            frame.setLocationRelativeTo(this);

            JTextArea textArea = new JTextArea();
            textArea.setEditable(false);
            if (controller.getListaObjetos().isEmpty()) {
                textArea.setText("Nenhuma objeto cadastrado");
            } else {
                StringBuilder sb = new StringBuilder();
                for (ObjetoPerdido obj : controller.getListaObjetos()) {
                    sb.append(obj).append("\n---\n");
                }
                textArea.setText(sb.toString());
            }
            JScrollPane scrollPane = new JScrollPane(textArea);
            frame.add(scrollPane);
            frame.setVisible(true);
        });

        listarRegistrosBtn.addActionListener(e -> {
            JFrame frame = new JFrame("Lista de Registros de Achados");
            frame.setSize(450, 450);
            frame.setLocationRelativeTo(this);

            JTextArea textArea = new JTextArea();
            textArea.setEditable(false);
            if (controller.getListaRegistros().isEmpty()) {
                textArea.setText("Nenhum registro de achado.");
            } else {
                StringBuilder sb = new StringBuilder();
                for (RegistroAchado r : controller.getListaRegistros()) {
                    sb.append(r).append("\n---\n");
                }
                textArea.setText(sb.toString());
            }

            JScrollPane scrollPane = new JScrollPane(textArea);
            frame.add(scrollPane);
            frame.setVisible(true);
        });

        // BOTÃO IMPRIMIR COM TRATAMENTO DE EXCEÇÃO
        imprimirBtn.addActionListener(e -> {
            try {
                String downloadsPath = "dados/RelatorioAchadosPerdidos.txt";
                PrintWriter writer = new PrintWriter(downloadsPath, "UTF-8");

                writer.println("=== RELATÓRIO DO SISTEMA DE ACHADOS E PERDIDOS ===\n");
                writer.println("Data: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
                writer.println("\n>> Pessoas cadastradas:");

                if (controller.getListaPessoas().isEmpty()) {
                    writer.println("Nenhuma pessoa cadastrada.");
                } else {
                    for (Pessoa p : controller.getListaPessoas()) {
                        writer.println(p);
                        writer.println("---");
                    }
                }

                writer.println("\n>> Objetos perdidos cadastrados:");
                if (controller.getListaObjetos().isEmpty()) {
                    writer.println("Nenhum objeto perdido foi cadastrado.");
                } else {
                    for (ObjetoPerdido obj : controller.getListaObjetos()) {
                        writer.println(obj);
                        writer.println("---");
                    }
                }

                writer.println("\n>> Registros de Achados:");
                if (controller.getListaRegistros().isEmpty()) {
                    writer.println("Nenhum registro de achado.");
                } else {
                    for (RegistroAchado r : controller.getListaRegistros()) {
                        writer.println(r);
                        writer.println("---");
                    }
                }

                writer.close();
                JOptionPane.showMessageDialog(this, "Relatório criado em: dados/RelatorioAchadosPerdidos.txt");

            } catch (Exception ex) {
                ArquivoUtil.salvar("ERRO ao gerar relatório: " + ex.getMessage());
                JOptionPane.showMessageDialog(this,
                        "Erro ao gerar relatório!\nDetalhes: " + ex.getMessage(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // BOTÃO SALVAR DADOS
        salvarBtn.addActionListener(e -> {
            controller.salvarDados();
            JOptionPane.showMessageDialog(this, "Dados salvos com sucesso!");
        });

        cadPessoaBtn.addActionListener(e -> abrirPessoaGUI());
        cadObjetoBtn.addActionListener(e -> abrirObjetoGUI());
        registrosBtn.addActionListener(e -> abrirRegistroGUI());
        sairBtn.addActionListener(e -> {
            controller.salvarDados(); // SALVA ANTES DE SAIR
            System.exit(0);
        });
    }

    // MÉTODOS PARA ABRIR JANELAS
    private void abrirPessoaGUI() {
        this.setVisible(false);
        new PessoaGUI(controller, this).setVisible(true);
    }

    private void abrirObjetoGUI() {
        this.setVisible(false);
        new ObjetoPerdidoGUI(controller, this).setVisible(true);
    }

    private void abrirRegistroGUI() {
        this.setVisible(false);
        new RegistroAchadoGUI(controller, this).setVisible(true);
    }

    // MAIN
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SistemaAchadosPerdidosGUI().setVisible(true));
    }
}