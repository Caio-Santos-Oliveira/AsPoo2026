package tiposDePagamentos;
import objetos.*;
import static cruds.CrudPagamentos.calcularTotal;

public class PagamentoPix implements Pagamento {
    @Override
    public void efetuarPagamento(Pedido pedido, double total) {
        System.out.println("Chave Pix: 12345678910");
        System.out.println("Valor total: R$" + calcularTotal(pedido));
        IO.readln("Confirme o pagamento e pressione Enter...");
        pedido.setPago(true);
        System.out.println("Pagamento via Pix confirmado!");
    }
}
