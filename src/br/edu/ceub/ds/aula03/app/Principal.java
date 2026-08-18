package br.edu.ceub.ds.aula03.app;

import javax.swing.SwingUtilities;
import br.edu.ceub.ds.aula03.view.TelaCadastroAluno;

public class Principal {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TelaCadastroAluno tela = new TelaCadastroAluno();
            tela.setVisible(true);
        });
    }
}