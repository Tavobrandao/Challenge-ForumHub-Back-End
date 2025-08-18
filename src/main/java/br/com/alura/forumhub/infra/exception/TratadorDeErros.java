package br.com.alura.forumhub.infra.exception;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;

@RestControllerAdvice
public class TratadorDeErros {

    // Trata erros de ID não encontrado (GET, PUT, DELETE)
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity tratarErro404() {
        return ResponseEntity.notFound().build();
    }

    // Trata erros de validação (campos em branco, nulos, etc. no POST e PUT)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity tratarErro400(MethodArgumentNotValidException ex) {
        var erros = ex.getFieldErrors();
        var listaDeErros = erros.stream().map(DadosErroValidacao::new).toList();
        return ResponseEntity.badRequest().body(listaDeErros);
    }

    // Trata erros de violação de constraints do banco (ex: título duplicado)
    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public ResponseEntity tratarErroDeConstraint(SQLIntegrityConstraintViolationException ex) {
        var mensagem = "Violação de restrição de integridade: " + ex.getMessage();
        return ResponseEntity.status(HttpStatus.CONFLICT).body(mensagem); // HTTP 409 Conflict
    }

    // DTO para formatar a resposta dos erros de validação
    private record DadosErroValidacao(String campo, String mensagem) {
        public DadosErroValidacao(FieldError erro) {
            this(erro.getField(), erro.getDefaultMessage());
        }
    }
}