package br.com.atendimento.collection;

import java.util.ArrayList;
import java.util.List;

import br.com.atendimento.iterator.FilaAtendimentoIterator;
import br.com.atendimento.iterator.IteratorSenha;
import br.com.atendimento.model.SenhaAtendimento;

public class FilaAtendimento {

    private List<SenhaAtendimento> senhas;

    public FilaAtendimento() {
        senhas = new ArrayList<>();
    }

    public void adicionarSenha(SenhaAtendimento senha) {
        senhas.add(senha);
    }

    public IteratorSenha criarIterator() {
        return new FilaAtendimentoIterator(senhas);
    }
}