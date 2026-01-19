package br.com.fiap.techchallenge2.domain.exceptions;

public class ItemCardapioInexistenteException extends RuntimeException{
    
    public ItemCardapioInexistenteException(String mensagem) {
        super(mensagem);
    }
}
