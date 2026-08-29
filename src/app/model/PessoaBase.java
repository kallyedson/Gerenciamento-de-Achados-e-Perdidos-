package app.model;

import java.io.Serializable;

// CLASSE ABSTRATA + SERIALIZABLE
public abstract class PessoaBase implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String Nome;
    protected String Documento;

    public PessoaBase(String Nome, String Documento) {
        this.Nome = Nome;
        this.Documento = Documento;
    }

    // MÉTODO ABSTRATO
    public abstract String getTipoPessoa();
}