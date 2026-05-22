package br.com.atendimento.main;

import br.com.atendimento.collection.FilaAtendimento;
import br.com.atendimento.iterator.IteratorSenha;
import br.com.atendimento.model.SenhaAtendimento;

public class Main {

    public static void main(String[] args) {

        FilaAtendimento fila = new FilaAtendimento();

        fila.adicionarSenha(
                new SenhaAtendimento(
                        "A001",
                        "Maria",
                        "Prioritário"
                )
        );

        fila.adicionarSenha(
                new SenhaAtendimento(
                        "A002",
                        "João",
                        "Normal"
                )
        );

        fila.adicionarSenha(
                new SenhaAtendimento(
                        "A003",
                        "Carlos",
                        "Financeiro"
                )
        );

        fila.adicionarSenha(
                new SenhaAtendimento(
                        "A004",
                        "Ana",
                        "Agendamento"
                )
        );

        fila.adicionarSenha(
                new SenhaAtendimento(
                        "A005",
                        "Pedro",
                        "Suporte"
                )
        );

        IteratorSenha iterator = fila.criarIterator();

        while (iterator.temProximo()) {

            SenhaAtendimento senha = iterator.proximo();

            System.out.println(
                    "Chamando senha: " + senha
            );
        }
    }
}