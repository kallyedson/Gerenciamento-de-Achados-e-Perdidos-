package app.model;

import java.io.Serializable;

public class RegistroAchado implements Serializable {
    private static final long serialVersionUID = 1L;
    private Pessoa quemEncontrou;
    private Pessoa quemDono;
    private ObjetoPerdido objeto;
    private String dataRegistro;

    // CONSTRUTOR
    public RegistroAchado(Pessoa quemEncontrou, ObjetoPerdido objeto, String dataRegistro) {
        this.quemEncontrou = quemEncontrou;
        this.objeto = objeto;
        this.dataRegistro = dataRegistro;
    }

    // ASSOCIAR DONO
    public void associarQuemDono(Pessoa dono) {
        this.quemDono = dono;
    }

    // FINALIZAR DEVOLUÇÃO
    public void finalizarDevolucao() {
        objeto.alterarEstatus("Devolvido");
    }

    // GETTER
    public ObjetoPerdido getObjeto() {
        return this.objeto;
    }

    // toString() PARA EXIBIÇÃO
    @Override
    public String toString() {
        return "Registro [" + dataRegistro + "] - " +
                objeto.getDescricao() + " - Encontrado por: " +
                (quemEncontrou != null ? quemEncontrou.getNome() : "N/A");
    }
}