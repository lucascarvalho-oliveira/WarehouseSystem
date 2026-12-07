package br.api.lucascode.br.warehousesystem.exception;

import br.api.lucascode.br.warehousesystem.exception.exceptions.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // Exception Unique
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErroResponse> handledadoDuplicado(
            DataIntegrityViolationException ex, HttpServletRequest request){

        ErroResponse erro = new ErroResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(erro, HttpStatus.BAD_REQUEST);
    }

    // Exception Validation
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> handlerArgumentNot(
            MethodArgumentNotValidException ex, HttpServletRequest request){

        ErroResponse erro = new ErroResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(erro, HttpStatus.BAD_REQUEST);
    }

    // Exception CNPJ
    @ExceptionHandler(CNPJIncorretoExceptions.class)
    public ResponseEntity<ErroResponse> handleCnpjIncorreto(
            CNPJIncorretoExceptions ex, HttpServletRequest request){

        ErroResponse erro = new ErroResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(erro, HttpStatus.BAD_REQUEST);
    }

    // Exception CPF
    @ExceptionHandler(CPFIncorretoExceptions.class)
    public ResponseEntity<ErroResponse> handleCpfIncorreto(
            CPFIncorretoExceptions ex, HttpServletRequest request){

        ErroResponse erro = new ErroResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(erro, HttpStatus.BAD_REQUEST);
    }

    // Exception CEP
    @ExceptionHandler(CepIncorretoExceptions.class)
    public ResponseEntity<ErroResponse> handleCepIncorreto(
            CepIncorretoExceptions ex, HttpServletRequest request){

        ErroResponse erro = new ErroResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(erro, HttpStatus.BAD_REQUEST);
    }

    // Exception Telefone
    @ExceptionHandler(TelefoneIncorretoExceptions.class)
    public ResponseEntity<ErroResponse> handleTelefoneIncorreto(
            TelefoneIncorretoExceptions ex, HttpServletRequest request){

        ErroResponse erro = new ErroResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(erro, HttpStatus.BAD_REQUEST);
    }

    // Exception senha
    @ExceptionHandler(SenhaIncorretaExceptions.class)
    public ResponseEntity<ErroResponse> handleSenhaIncorreto(
            SenhaIncorretaExceptions ex, HttpServletRequest request){

        ErroResponse erro = new ErroResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(erro, HttpStatus.BAD_REQUEST);
    }
}
