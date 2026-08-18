package br.edu.ceub.ds.aula03.service;

import java.util.ArrayList;
import java.util.List;
import br.edu.ceub.ds.aula03.model.Aluno;

public class CadastroAlunos {
    private List<Aluno> alunos;

    public CadastroAlunos() {
        this.alunos = new ArrayList<>();
    }

    public void adicionarAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    // Método adicionado no Passo 6
    public int contarAlunos() {
        return alunos.size();
    }
}