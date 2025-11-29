package br.com.atividade04.model;

public class Moeda {

    private String codigo;
    private String codigoEm;
    private String nome;

    public Moeda() {
    }

    public Moeda(String codigo, String codigoEm, String nome) {
        this.codigo = codigo;
        this.codigoEm = codigoEm;
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigoEm() {
        return codigoEm;
    }

    public void setCodigoEm(String codigoEm) {
        this.codigoEm = codigoEm;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return nome + " (" + codigo + "/" + codigoEm + ")";
    }
}
