package br.com.fiap.entities;

public class Empresa {
    private String cnpj;
    private String nomeFantasia;
    private String razaoSocial;
    private String segmento;

    //metodo construtor com parametro vazio
    public Empresa() {
    }

    //metodo construtor com parametro cheio
    public Empresa(String cnpj, String nomeFantasia, String razaoSocial, String segmento) {
        this.cnpj = cnpj;
        this.nomeFantasia = nomeFantasia;
        this.razaoSocial = razaoSocial;
        this.segmento = segmento;
    }

    //metodo getters e setters
    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getNomeFantasia() {
        return nomeFantasia;
    }

    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public String getSegmento() {
        return segmento;
    }

    public void setSegmento(String segmento) {
        this.segmento = segmento;
    }

    //toString
    @Override
    public String toString() {
        return "Empresa" +
                "\ncnpj='" + cnpj + '\'' +
                "\nnomeFantasia='" + nomeFantasia + '\'' +
                "\nrazaoSocial='" + razaoSocial + '\'' +
                "\nsegmento='" + segmento + '\'';
    }
}
