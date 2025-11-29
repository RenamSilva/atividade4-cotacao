package br.com.atividade04.model;

import com.google.gson.annotations.SerializedName;

import java.math.BigDecimal;

public class Cotacao {

    private String code;
    private String codein;
    private String name;
    private BigDecimal bid;

    @SerializedName("create_date")
    private String createDate;

    private Moeda moeda;

    public Cotacao() {
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCodein() {
        return codein;
    }

    public void setCodein(String codein) {
        this.codein = codein;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getBid() {
        return bid;
    }

    public void setBid(BigDecimal bid) {
        this.bid = bid;
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    public Moeda getMoeda() {
        return moeda;
    }

    public void setMoeda(Moeda moeda) {
        this.moeda = moeda;
    }

    @Override
    public String toString() {
        return "Cotação de " + (moeda != null ? moeda.toString() : name) +
                "\nValor de compra (bid): " + bid +
                "\nData/Hora: " + createDate;
    }
}
