package br.com.fiapride.model;

public class Caminhao extends Veiculo {

    public Caminhao(double capacidade) {
        super(capacidade);
    }

    @Override
    public void exibirTipo() {
        System.out.println("Entrega realizada com Caminhão");
    }
}