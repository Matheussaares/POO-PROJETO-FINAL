package br.com.oficinabike.exception;

public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(String recurso, Long id) {
        super("Não existe " + recurso + " com o id " + id);
    }
}
