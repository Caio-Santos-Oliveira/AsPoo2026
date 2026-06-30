package tiposDePagamentos;
import objetos.*;
import static cruds.CrudPagamentos.calcularTotal;

public class PagamentoDinheiro implements Pagamento {
    @Override
    public void efetuarPagamento(Pedido pedido, double total) {
        double valorEntregue = Double.parseDouble(IO.readln("Valor entregue: R$"));
        System.out.println("Troco: R$" + (valorEntregue - total));
        pedido.setPago(true);
        System.out.println("Pagamento em Dinheiro confirmado!");
    }
}
