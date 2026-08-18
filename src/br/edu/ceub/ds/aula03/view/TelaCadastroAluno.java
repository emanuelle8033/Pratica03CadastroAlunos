package br.edu.ceub.ds.aula03.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import br.edu.ceub.ds.aula03.model.Aluno;
import br.edu.ceub.ds.aula03.service.CadastroAlunos;

public class TelaCadastroAluno extends JFrame {

    private JTextField txtNome;
    private JTextField txtMatricula;
    private JTextArea areaResultado;
    private CadastroAlunos cadastro;

    public TelaCadastroAluno() {
        cadastro = new CadastroAlunos();

        setTitle("Cadastro de Alunos");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Painel de Formulario (Entradas)
        JPanel painelEntrada = new JPanel(new FlowLayout());
        
        painelEntrada.add(new JLabel("Nome:"));
        txtNome = new JTextField(12);
        painelEntrada.add(txtNome);

        painelEntrada.add(new JLabel("Matrícula:"));
        txtMatricula = new JTextField(10);
        painelEntrada.add(txtMatricula);

        // Botões
        JButton botaoCadastrar = new JButton("Cadastrar");
        JButton botaoListar = new JButton("Listar Alunos");
        
        // Botão adicionado no Passo 6
        JButton botaoTotal = new JButton("Total de alunos");

        painelEntrada.add(botaoCadastrar);
        painelEntrada.add(botaoListar);
        painelEntrada.add(botaoTotal);

        add(painelEntrada, BorderLayout.NORTH);

        // Área de Resultado
        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        // Ações dos Botões
        botaoCadastrar.addActionListener(e -> cadastrarAluno());
        botaoListar.addActionListener(e -> listarAlunos());
        
        // Ação do Botão adicionada no Passo 6
        botaoTotal.addActionListener(e -> mostrarTotalAlunos());
    }

    private void cadastrarAluno() {
        String nome = txtNome.getText().trim();
        String matricula = txtMatricula.getText().trim();

        if (nome.isEmpty() || matricula.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Aluno aluno = new Aluno(nome, matricula);
        cadastro.adicionarAluno(aluno);

        txtNome.setText("");
        txtMatricula.setText("");
        areaResultado.setText("Aluno cadastrado com sucesso!\n" + aluno);
    }

    private void listarAlunos() {
        if (cadastro.getAlunos().isEmpty()) {
            areaResultado.setText("Nenhum aluno cadastrado.");
            return;
        }

        StringBuilder sb = new StringBuilder("--- Lista de Alunos ---\n");
        for (Aluno a : cadastro.getAlunos()) {
            sb.append(a).append("\n");
        }
        areaResultado.setText(sb.toString());
    }

    // Método auxiliar adicionado no Passo 6
    private void mostrarTotalAlunos() {
        areaResultado.setText("Total de alunos: " + cadastro.contarAlunos());
    }
}