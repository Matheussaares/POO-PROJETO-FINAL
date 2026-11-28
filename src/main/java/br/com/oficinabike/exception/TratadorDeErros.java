package br.com.oficinabike.exception;

import br.com.oficinabike.dto.ErroResponseDTO;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class TratadorDeErros {

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErroResponseDTO tratarRecursoNaoEncontrado(RecursoNaoEncontradoException excecao) {
        return ErroResponseDTO.de(HttpStatus.NOT_FOUND.value(), excecao.getMessage());
    }

    @ExceptionHandler(RegraNegocioException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErroResponseDTO tratarRegraNegocio(RegraNegocioException excecao) {
        return ErroResponseDTO.de(HttpStatus.CONFLICT.value(), excecao.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroResponseDTO tratarCamposInvalidos(MethodArgumentNotValidException excecao) {
        List<ErroResponseDTO.CampoInvalido> campos = excecao.getBindingResult().getFieldErrors().stream()
                .map(erro -> new ErroResponseDTO.CampoInvalido(erro.getField(), erro.getDefaultMessage()))
                .toList();
        return ErroResponseDTO.de(HttpStatus.BAD_REQUEST.value(), "Existem campos inválidos na requisição", campos);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroResponseDTO tratarParametroInvalido(MethodArgumentTypeMismatchException excecao) {
        return ErroResponseDTO.de(HttpStatus.BAD_REQUEST.value(),
                "O valor '" + excecao.getValue() + "' não é válido para o parâmetro " + excecao.getName());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroResponseDTO tratarCorpoInvalido() {
        return ErroResponseDTO.de(HttpStatus.BAD_REQUEST.value(), "O corpo da requisição está mal formatado ou tem algum valor inválido");
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErroResponseDTO tratarViolacaoDeIntegridade() {
        return ErroResponseDTO.de(HttpStatus.CONFLICT.value(), "A operação não pode ser feita porque o registro está ligado a outros dados");
    }
}
