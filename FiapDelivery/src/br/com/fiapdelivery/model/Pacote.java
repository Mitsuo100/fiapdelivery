package br.com.fiapdelivery.model;

public class Pacote implements Rastreavel {

    private String codigo;
    private double peso;
    private String status;

    public Pacote() {
        this("SEM_CODIGO", 0.0, "Pendente");
    }

    public Pacote(String codigo, double peso, String status) {
        this.codigo = codigo;
        this.peso = peso;
        this.status = status;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {

        if (codigo != null && !codigo.isEmpty()) {
            this.codigo = codigo;
        }
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {

        if (peso > 0) {
            this.peso = peso;
        }
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {

        if (status != null && !status.isEmpty()) {
            this.status = status;
        }
    }

    public boolean atualizarStatus(String novoStatus) {

        if (novoStatus == null || novoStatus.isEmpty()) {
            return false;
        }

        this.status = novoStatus;
        return true;
    }

    @Override
    public void rastrear() {
        System.out.println("Pacote " + codigo +
                " rastreado pela " + EMPRESA);
    }
}