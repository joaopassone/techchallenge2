package br.com.fiap.techchallenge2.domain.exceptions;

public class UsuarioInexistenteException extends RuntimeException {
    
    public UsuarioInexistenteException(String mensagem) {
        super(mensagem);
    }
}
