package br.com.fiapdelivery.model;

public abstract class Veiculo {

    private double capacidade;

    public Veiculo(double capacidade) {
        this.capacidade = capacidade;
    }

    public double getCapacidade() {
        return capacidade;
    }

    public abstract void exibirTipo();
}