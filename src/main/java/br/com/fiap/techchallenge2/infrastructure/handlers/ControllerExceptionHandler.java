package br.com.fiap.techchallenge2.infrastructure.handlers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import br.com.fiap.techchallenge2.application.dtos.error.ErrorMessageDTO;
import br.com.fiap.techchallenge2.application.dtos.error.ValidationErrorDTO;
import br.com.fiap.techchallenge2.domain.exceptions.EmailExistenteException;
import br.com.fiap.techchallenge2.domain.exceptions.ItemCardapioInexistenteException;
import br.com.fiap.techchallenge2.domain.exceptions.RestauranteInexistenteException;
import br.com.fiap.techchallenge2.domain.exceptions.TipoUsuarioInexistenteException;
import br.com.fiap.techchallenge2.domain.exceptions.UsuarioInexistenteException;
import br.com.fiap.techchallenge2.domain.exceptions.UsuarioNaoDonoRestauranteException;

@RestControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorDTO> handlerMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        var status = HttpStatus.BAD_REQUEST;
        List<String> errors = new ArrayList<>();

        for (var error: e.getBindingResult().getFieldErrors()) {
            errors.add(error.getField() + ": " + error.getDefaultMessage());
        };
        
        return ResponseEntity.status(status.value()).body(new ValidationErrorDTO(errors, status.value()));
    }
    
    @ExceptionHandler(UsuarioInexistenteException.class)
    public ResponseEntity<ErrorMessageDTO> handlerUsuarioInexistenteException(UsuarioInexistenteException e) {
        var status = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(status.value()).body(new ErrorMessageDTO(e.getMessage(), status.value()));
    }

    @ExceptionHandler(TipoUsuarioInexistenteException.class)
    public ResponseEntity<ErrorMessageDTO> handlerTipoUsuarioInexistenteException(TipoUsuarioInexistenteException e) {
        var status = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(status.value()).body(new ErrorMessageDTO(e.getMessage(), status.value()));
    }

    @ExceptionHandler(EmailExistenteException.class)
    public ResponseEntity<ErrorMessageDTO> handlerEmailExistenteException(EmailExistenteException e) {
        var status = HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status.value()).body(new ErrorMessageDTO(e.getMessage(), status.value()));
    }

    @ExceptionHandler(RestauranteInexistenteException.class)
    public ResponseEntity<ErrorMessageDTO> handlerRestauranteInexistenteException(RestauranteInexistenteException e) {
        var status = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(status.value()).body(new ErrorMessageDTO(e.getMessage(), status.value()));
    }

    @ExceptionHandler(UsuarioNaoDonoRestauranteException.class)
    public ResponseEntity<ErrorMessageDTO> handlerUsuarioNaoDonoRestauranteException(UsuarioNaoDonoRestauranteException e) {
        var status = HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status.value()).body(new ErrorMessageDTO(e.getMessage(), status.value()));
    }

    @ExceptionHandler(ItemCardapioInexistenteException.class)
    public ResponseEntity<ErrorMessageDTO> handlerItemCardapioInexistenteException(ItemCardapioInexistenteException e) {
        var status = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(status.value()).body(new ErrorMessageDTO(e.getMessage(), status.value()));
    }
}
