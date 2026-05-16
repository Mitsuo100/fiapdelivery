package br.com.fiapdelivery.main;

import br.com.fiapdelivery.model.*;

public class SistemaPrincipal {

    public static void main(String[] args) {

        Veiculo veiculo = new Caminhao(500.0);

        Pacote pacote = new Pacote("BR999", 20.5, "Pendente");

        Pacote pacotePadrao = new Pacote();

        boolean atualizado = pacote.atualizarStatus("Em transporte!");

        System.out.println("Status atualizado: " + atualizado);
        System.out.println("Novo status: " + pacote.getStatus());

        pacote.setPeso(25.0);

        System.out.println("Peso atualizado: " + pacote.getPeso());

        System.out.println("Pacote padrão: " + pacotePadrao.getCodigo());

        veiculo.exibirTipo();

        pacote.rastrear();

        Rota rota = new Rota(pacote, veiculo);

        rota.iniciarEntrega();
    }
}