package br.com.fiap.techchallenge2.domain.exceptions;

public class EmailExistenteException extends RuntimeException {
    
    public EmailExistenteException(String mensagem) {
        super(mensagem);
    }
}
