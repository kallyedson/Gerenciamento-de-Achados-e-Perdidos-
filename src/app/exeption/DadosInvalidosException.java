package app.exeption;

// EXCEÇÃO PERSONALIZADA PARA VALIDAÇÃO DE DADOS
public class DadosInvalidosException extends Exception {
    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
}