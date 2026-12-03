package br.api.lucascode.br.warehousesystem.exception;

import br.api.lucascode.br.warehousesystem.exception.exceptions.CepIncorretoExceptions;
import br.api.lucascode.br.warehousesystem.exception.exceptions.CPFIncorretoException;
import br.api.lucascode.br.warehousesystem.exception.exceptions.CNPJIncorretoException;
import br.api.lucascode.br.warehousesystem.exception.exceptions.TelefoneIncorretoException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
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

    // Exception CNPJ
    @ExceptionHandler(CNPJIncorretoException.class)
    public ResponseEntity<ErroResponse> handleCnpjIncorreto(
            CNPJIncorretoException ex, HttpServletRequest request){

        ErroResponse erro = new ErroResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(erro, HttpStatus.BAD_REQUEST);
    }

    // Exception CPF
    @ExceptionHandler(CPFIncorretoException.class)
    public ResponseEntity<ErroResponse> handleCpfIncorreto(
            CPFIncorretoException ex, HttpServletRequest request){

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
    @ExceptionHandler(TelefoneIncorretoException.class)
    public ResponseEntity<ErroResponse> handleTelefoneIncorreto(
            TelefoneIncorretoException ex, HttpServletRequest request){

        ErroResponse erro = new ErroResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage()
        );
        return new ResponseEntity<>(erro, HttpStatus.BAD_REQUEST);
    }
}
