package br.com.fiap.techchallenge2.domain.exceptions;

public class UsuarioNaoDonoRestauranteException extends RuntimeException {
    
    public UsuarioNaoDonoRestauranteException(String mensagem) {
        super(mensagem);
    }
}
