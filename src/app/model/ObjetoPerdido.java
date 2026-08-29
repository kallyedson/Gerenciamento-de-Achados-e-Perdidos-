package app.model;

import java.io.Serializable;

public class ObjetoPerdido implements Serializable {
    private static final long serialVersionUID = 1L;
    private String descricao;
    private String categoria;
    private String localEncontrado;
    private String status;

    // CONSTRUTOR COM SOBRECARGA
    public ObjetoPerdido(String descricao, String categoria, String localEncontrado) {
        this.descricao = descricao;
        this.categoria = categoria;
        this.localEncontrado = localEncontrado;
        this.status = "Perdido";
    }

    // SEGUNDO CONSTRUTOR - SOBRECARGA
    public ObjetoPerdido(String descricao) {
        this.descricao = descricao;
        this.status = "Perdido";
    }

    // GETTERS
    public String getDescricao() { return descricao; }
    public String getCategoria() { return categoria; }
    public String getLocalEncontrado() { return localEncontrado; }
    public String getStatus() { return status; }

    // ALTERAR STATUS
    public void alterarEstatus(String novoStatus) {
        this.status = novoStatus;
    }

    // SOBRESCRITA DE toString()
    @Override
    public String toString() {
        return "\nDESCRIÇÃO: " + descricao +
                "\nCATEGORIA: " + categoria +
                "\nLOCAL: " + localEncontrado +
                "\nSTATUS: " + status;
    }
}