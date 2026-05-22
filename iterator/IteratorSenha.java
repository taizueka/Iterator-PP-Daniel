package br.com.atendimento.iterator;

import br.com.atendimento.model.SenhaAtendimento;

public interface IteratorSenha {

    boolean temProximo();

    SenhaAtendimento proximo();
}