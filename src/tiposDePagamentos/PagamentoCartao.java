package tiposDePagamentos;
import objetos.*;
import static cruds.CrudPagamentos.calcularTotal;

public class PagamentoCartao implements Pagamento {
    @Override
    public void efetuarPagamento(Pedido pedido,  double total) {
        int parcelas = Integer.parseInt(IO.readln("Quantas parcelas? "));
        System.out.println("Total: R$" + total + " em " + parcelas + "x de R$" + (total/parcelas));
        pedido.setPago(true);
        System.out.println("Pagamento via Cartão confirmado!");
    }
}
