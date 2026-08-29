package app.util;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ArquivoUtil {

    // VARIÁVEL DE CLASSE (static)
    private static final String NOME_ARQUIVO = "dados/dados.txt";

    // SALVAR TEXTO NO ARQUIVO
    public static void salvar(String texto) {
        try {
            // GARANTIR QUE A PASTA EXISTE
            new File("dados").mkdirs();

            FileWriter fw = new FileWriter(NOME_ARQUIVO, true);
            fw.write(texto + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Erro ao salvar no arquivo: " + e.getMessage());
        }
    }
}