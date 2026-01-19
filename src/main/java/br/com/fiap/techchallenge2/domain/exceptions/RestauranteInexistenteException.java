package br.com.fiap.techchallenge2.domain.exceptions;

public class RestauranteInexistenteException extends RuntimeException {
    
    public RestauranteInexistenteException(String mensagem) {
        super(mensagem);
    }
}
