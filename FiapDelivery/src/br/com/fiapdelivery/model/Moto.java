package br.com.fiapdelivery.model;

public class Moto extends Veiculo {

    private boolean bau;

    public Moto(double capacidade, boolean bau) {
        super(capacidade);
        this.bau = bau;
    }

    public boolean isBau() {
        return bau;
    }

    @Override
    public void exibirTipo() {
        System.out.println("Entrega realizada com Moto");
    }
}