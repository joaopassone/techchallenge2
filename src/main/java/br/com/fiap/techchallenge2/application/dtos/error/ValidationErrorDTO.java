package br.com.fiap.techchallenge2.application.dtos.error;

import java.util.List;

public record ValidationErrorDTO(List<String> errors, int status) {}
