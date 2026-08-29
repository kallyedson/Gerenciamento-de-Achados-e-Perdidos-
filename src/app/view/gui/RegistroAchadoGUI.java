package app.view.gui;

import app.controller.SistemaController;
import app.model.ObjetoPerdido;
import app.model.Pessoa;
import app.model.RegistroAchado;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RegistroAchadoGUI extends JFrame {
    private JComboBox<Pessoa> donoCombo;
    private JComboBox<Pessoa> encontrouCombo;
    private JComboBox<ObjetoPerdido> objetoCombo;
    private JTextArea outputArea;

    // CONTROLLER DO MVC
    private SistemaController controller;
    private SistemaAchadosPerdidosGUI parent;

    // CONSTRUTOR RECEBE CONTROLLER
    public RegistroAchadoGUI(SistemaController controller, SistemaAchadosPerdidosGUI parent) {
        this.controller = controller;
        this.parent = parent;

        setTitle("Registro de Achados");
        setSize(900, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(parent);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Objeto:"), gbc);
        gbc.gridx = 1;

        // USANDO DADOS DO CONTROLLER
        objetoCombo = new JComboBox<>(controller.getListaObjetos().toArray(new ObjetoPerdido[0]));
        add(objetoCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Encontrado por:"), gbc);
        gbc.gridx = 1;

        // USANDO DADOS DO CONTROLLER
        encontrouCombo = new JComboBox<>(controller.getListaPessoas().toArray(new Pessoa[0]));
        add(encontrouCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Possível dono:"), gbc);
        gbc.gridx = 1;

        // USANDO DADOS DO CONTROLLER
        donoCombo = new JComboBox<>(controller.getListaPessoas().toArray(new Pessoa[0]));
        add(donoCombo, gbc);

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        JButton registrarBtn = new JButton("Registrar Achado");
        JButton devolverBtn = new JButton("Finalizar Devolução");
        JButton voltarBtn = new JButton("Voltar");
        botoes.add(voltarBtn);
        botoes.add(registrarBtn);
        botoes.add(devolverBtn);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(botoes, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        outputArea = new JTextArea(8, 40);
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), gbc);

        voltarBtn.addActionListener(e -> {
            dispose();
            parent.setVisible(true);
        });
        registrarBtn.addActionListener(e -> registrarAchado());
        devolverBtn.addActionListener(e -> finalizarDevolucao());
    }

    // REGISTRAR ACHADO
    private void registrarAchado() {
        try {
            ObjetoPerdido objeto = (ObjetoPerdido) objetoCombo.getSelectedItem();
            Pessoa encontrou = (Pessoa) encontrouCombo.getSelectedItem();
            Pessoa dono = (Pessoa) donoCombo.getSelectedItem();

            if (objeto == null || encontrou == null || dono == null) {
                JOptionPane.showMessageDialog(this, "Selecione todas as opções.");
                return;
            }

            String dataAtual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

            RegistroAchado registro = new RegistroAchado(encontrou, objeto, dataAtual);
            registro.associarQuemDono(dono);

            // REGISTRA VIA CONTROLLER (MVC)
            controller.registrarAchado(registro);

            outputArea.append("✓ Registrado: " + registro + "\n---\n");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao registrar achado: " + e.getMessage());
        }
    }

    // FINALIZAR DEVOLUÇÃO
    private void finalizarDevolucao() {
        try {
            if (controller.getListaRegistros().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nenhum registro para devolver.");
                return;
            }

            RegistroAchado ultimo = controller.getListaRegistros().get(controller.getListaRegistros().size() - 1);
            ultimo.finalizarDevolucao();

            outputArea.append("✓ Devolução concluída: " + ultimo.getObjeto().getDescricao() + "\n");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao finalizar devolução: " + e.getMessage());
        }
    }
}