package br.com.fiap.techchallenge2.domain.entities;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode
@AllArgsConstructor
public class Usuario {
    
    private UUID id;
    private String nome;
    private String email;
    private int tipoUsuario;

    public Usuario(String nome, String email, int tipoUsuario) {
        this.nome = nome;
        this.email = email;
        this.tipoUsuario = tipoUsuario;
    }
}
