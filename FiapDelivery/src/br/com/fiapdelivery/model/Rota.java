package br.com.fiapdelivery.model;

public class Rota {

    private Pacote pacote;
    private Veiculo veiculo;

    public Rota(Pacote pacote, Veiculo veiculo) {
        this.pacote = pacote;
        this.veiculo = veiculo;
    }

    public void iniciarEntrega() {

        System.out.println(
                "Levando pacote " +
                        pacote.getCodigo() +
                        " (" +
                        pacote.getPeso() +
                        "kg) no veículo com capacidade de " +
                        veiculo.getCapacidade() +
                        "kg"
        );
    }
}