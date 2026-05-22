package br.com.atendimento.iterator;

import java.util.List;

import br.com.atendimento.model.SenhaAtendimento;

public class FilaAtendimentoIterator implements IteratorSenha {

    private List<SenhaAtendimento> senhas;
    private int posicaoAtual;

    public FilaAtendimentoIterator(List<SenhaAtendimento> senhas) {
        this.senhas = senhas;
        this.posicaoAtual = 0;
    }

    @Override
    public boolean temProximo() {
        return posicaoAtual < senhas.size();
    }

    @Override
    public SenhaAtendimento proximo() {

        SenhaAtendimento senha = senhas.get(posicaoAtual);

        posicaoAtual++;

        return senha;
    }
}