package app.controller;

import app.model.ObjetoPerdido;
import app.model.Pessoa;
import app.model.RegistroAchado;
import app.util.ArquivoUtil;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

// controller do mvc
public class SistemaController {

    // COLEÇÕES
    private List<Pessoa> listaPessoas = new ArrayList<>();
    private List<ObjetoPerdido> listaObjetos = new ArrayList<>();
    private List<RegistroAchado> listaRegistros = new ArrayList<>();

    // CONSTANTES PARA ARQUIVOS DE PERSISTÊNCIA
    private static final String ARQUIVO_PESSOAS = "dados/pessoas.dat";
    private static final String ARQUIVO_OBJETOS = "dados/objetos.dat";
    private static final String ARQUIVO_REGISTROS = "dados/registros.dat";

    // GETTERS PARA AS VIEWS ACESSAREM (MVC)
    public List<Pessoa> getListaPessoas() {
        return listaPessoas;
    }

    public List<ObjetoPerdido> getListaObjetos() {
        return listaObjetos;
    }

    public List<RegistroAchado> getListaRegistros() {
        return listaRegistros;
    }

    // adiciona uma pessoa ao sistema
    public void adicionarPessoa(Pessoa p) {
        listaPessoas.add(p);
    }

    // adiciona um objeto perdido
    public void adicionarObjeto(ObjetoPerdido o) {
        listaObjetos.add(o);
    }

    // registra um achado
    public void registrarAchado(RegistroAchado r) {
        listaRegistros.add(r);
    }

    // busca objeto pela descrição
    public ObjetoPerdido buscarObjetoPorDescricao(String descricao) {
        for (ObjetoPerdido o : listaObjetos) {
            if (o.getDescricao().equalsIgnoreCase(descricao)) {
                return o;
            }
        }
        return null;
    }

    // retorna lista de objetos perdidos
    public List<ObjetoPerdido> getObjetosPerdidos() {
        List<ObjetoPerdido> perdidos = new ArrayList<>();
        for (ObjetoPerdido o : listaObjetos) {
            if (o.getStatus().equals("Perdido")) {
                perdidos.add(o);
            }
        }
        return perdidos;
    }

    // =========================================================================
    // MÉTODOS PARA PERSISTÊNCIA DE DADOS
    // =========================================================================

    // salva todos os dados do sistema em arquivos binários
    public void salvarDados() {
        try {
            // cria pasta dados se não existir
            new File("dados").mkdirs();

            // salva lista de pessoas
            ObjectOutputStream oosPessoas = new ObjectOutputStream(new FileOutputStream(ARQUIVO_PESSOAS));
            oosPessoas.writeObject(listaPessoas);
            oosPessoas.close();

            // salva lista de objetos
            ObjectOutputStream oosObjetos = new ObjectOutputStream(new FileOutputStream(ARQUIVO_OBJETOS));
            oosObjetos.writeObject(listaObjetos);
            oosObjetos.close();

            // salva lista de registros
            ObjectOutputStream oosRegistros = new ObjectOutputStream(new FileOutputStream(ARQUIVO_REGISTROS));
            oosRegistros.writeObject(listaRegistros);
            oosRegistros.close();

            ArquivoUtil.salvar("Dados salvos com sucesso em: " + new java.util.Date());

        } catch (IOException e) {
            ArquivoUtil.salvar("ERRO ao salvar dados: " + e.getMessage());
        }
    }

    // carrega todos os dados do sistema a partir dos arquivos binários
    @SuppressWarnings("unchecked")
    public void carregarDados() {
        try {
            // carrega lista de pessoas se o arquivo existir
            if (new File(ARQUIVO_PESSOAS).exists()) {
                ObjectInputStream oisPessoas = new ObjectInputStream(new FileInputStream(ARQUIVO_PESSOAS));
                listaPessoas = (List<Pessoa>) oisPessoas.readObject();
                oisPessoas.close();
            }

            // carrega lista de objetos se o arquivo existir
            if (new File(ARQUIVO_OBJETOS).exists()) {
                ObjectInputStream oisObjetos = new ObjectInputStream(new FileInputStream(ARQUIVO_OBJETOS));
                listaObjetos = (List<ObjetoPerdido>) oisObjetos.readObject();
                oisObjetos.close();
            }

            // carrega lista de registros se o arquivo existir
            if (new File(ARQUIVO_REGISTROS).exists()) {
                ObjectInputStream oisRegistros = new ObjectInputStream(new FileInputStream(ARQUIVO_REGISTROS));
                listaRegistros = (List<RegistroAchado>) oisRegistros.readObject();
                oisRegistros.close();
            }

            ArquivoUtil.salvar("Dados carregados com sucesso em: " + new java.util.Date());

        } catch (IOException | ClassNotFoundException e) {
            ArquivoUtil.salvar("ERRO ao carregar dados: " + e.getMessage());
        }
    }
}