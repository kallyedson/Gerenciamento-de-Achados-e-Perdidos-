package app.model;

import java.io.Serializable;

// HERANÇA + SERIALIZABLE PARA PERSISTÊNCIA
public class Pessoa extends PessoaBase implements Serializable {
    private static final long serialVersionUID = 1L;
    private String Telefone;

    // CONSTRUTOR
    public Pessoa(String Nome, String Telefone, String Documento) {
        super(Nome, Documento);
        this.Telefone = Telefone;
    }

    // GETTERS
    public String getNome() {
        return Nome;
    }

    public String getTelefone() {
        return Telefone;
    }

    public String getDocumento() {
        return Documento;
    }

    // ATUALIZA CONTATO
    public void atualizarContato(String novoTelefone) {
        this.Telefone = novoTelefone;
    }

    // SOBRESCRITA DE MÉTODO ABSTRATO
    @Override
    public String getTipoPessoa() {
        return "Pessoa cadastrada no sistema";
    }

    // SOBRESCRITA DE toString()
    @Override
    public String toString() {
        return "Nome: " + Nome +
                "\nTelefone: " + Telefone +
                "\nDocumento: " + Documento;
    }
}