package tiposDePagamentos;
import objetos.*;

public class PagamentoFactory {

    public static Pagamento criarPagamento(int opcao) {
        switch (opcao) {
            case 1: return new PagamentoPix();
            case 2: return new PagamentoCartao();
            case 3: return new PagamentoDinheiro();
            default: return null;
        }
    }
}
