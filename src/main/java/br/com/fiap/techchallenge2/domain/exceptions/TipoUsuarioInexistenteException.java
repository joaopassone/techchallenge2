package br.com.fiap.techchallenge2.domain.exceptions;

public class TipoUsuarioInexistenteException extends RuntimeException {
    
    public TipoUsuarioInexistenteException(String mensagem) {
        super(mensagem);
    }
}
