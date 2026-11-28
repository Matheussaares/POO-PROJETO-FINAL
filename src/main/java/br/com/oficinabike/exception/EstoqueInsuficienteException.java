package br.com.oficinabike.exception;

import java.util.List;

public class EstoqueInsuficienteException extends RegraNegocioException {

    public EstoqueInsuficienteException(String nomePeca, int quantidadeEmEstoque, int quantidadeNecessaria) {
        super("Estoque insuficiente para a peça " + descreverFalta(nomePeca, quantidadeEmEstoque, quantidadeNecessaria));
    }

    public EstoqueInsuficienteException(List<String> faltas) {
        super("A ordem de serviço não pode ser concluída por falta de estoque. " + String.join(" ", faltas));
    }

    public static String descreverFalta(String nomePeca, int quantidadeEmEstoque, int quantidadeNecessaria) {
        return nomePeca + ": há " + quantidadeEmEstoque + " em estoque e a quantidade necessária é "
                + quantidadeNecessaria + ".";
    }
}
